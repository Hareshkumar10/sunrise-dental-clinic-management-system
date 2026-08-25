package sunrise.dental.clinic.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import sunrise.dental.clinic.dao.BillingDao.BillableAppointment;
import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.Bill;

import java.math.BigDecimal;
import java.sql.*;

class BillingServiceIntegrationTest {
    static {
        System.setProperty("AUDIT_ENABLED", "false");
    }

    private final BillingService service = new BillingService();

    @Test
    void seededInvoiceAndSummaryLoad() throws Exception {
        assertFalse(service.findBills("INV-2026-0841", "").isEmpty());
        assertNotNull(service.getSummary().outstanding());
    }

    @Test
    void invoiceAndPaymentsUpdateBalanceTransactionally() throws Exception {
        startAdministratorSession();
        BillableAppointment appointment =
                service.getUnbilledAppointments().stream()
                        .filter(a -> a.number().equals("APT-1025"))
                        .findFirst()
                        .orElseThrow();
        Bill created = null;
        try {
            created =
                    service.createInvoice(
                            appointment,
                            new BigDecimal("1000.00"),
                            new BigDecimal("500.00"),
                            new BigDecimal("100.00"));
            assertEquals(new BigDecimal("1400.00"), created.totalAmount());
            service.recordPayment(created, new BigDecimal("400.00"), "Cash", null);
            Bill partial = service.findBills(created.billNumber(), "").getFirst();
            assertEquals("PARTIALLY_PAID", partial.paymentStatus());
            service.recordPayment(partial, new BigDecimal("1000.00"), "Card", "TEST-REF-001");
            Bill paid = service.findBills(created.billNumber(), "").getFirst();
            assertEquals("PAID", paid.paymentStatus());
            assertEquals(BigDecimal.ZERO.setScale(2), paid.balance());
        } finally {
            if (created != null) removeTestBill(created.id());
        }
    }

    private void startAdministratorSession() {
        AccountService.LoginResult login = AccountService.getInstance().login("admin", "Admin@123");
        assertTrue(login.isSuccessful(), login.getMessage());
        SessionContext.start(login.getAccount());
    }

    private void removeTestBill(long id) throws Exception {
        try (Connection c = DatabaseConnection.getConnection()) {
            try (PreparedStatement amounts =
                    c.prepareStatement(
                            "SELECT payment_id,amount FROM payments WHERE bill_id=? ORDER BY amount"
                                    + " DESC")) {
                amounts.setLong(1, id);
                try (ResultSet r = amounts.executeQuery()) {
                    while (r.next()) {
                        try (PreparedStatement reset =
                                        c.prepareStatement(
                                                "UPDATE bills SET"
                                                    + " amount_paid=?,payment_status='PARTIALLY_PAID'"
                                                    + " WHERE bill_id=?");
                                PreparedStatement payment =
                                        c.prepareStatement(
                                                "DELETE FROM payments WHERE payment_id=?")) {
                            reset.setBigDecimal(1, r.getBigDecimal("amount"));
                            reset.setLong(2, id);
                            reset.executeUpdate();
                            payment.setLong(1, r.getLong("payment_id"));
                            payment.executeUpdate();
                        }
                    }
                }
            }
            try (PreparedStatement i =
                            c.prepareStatement("DELETE FROM bill_items WHERE bill_id=?");
                    PreparedStatement b = c.prepareStatement("DELETE FROM bills WHERE bill_id=?")) {
                i.setLong(1, id);
                i.executeUpdate();
                b.setLong(1, id);
                b.executeUpdate();
            }
        }
    }
}
