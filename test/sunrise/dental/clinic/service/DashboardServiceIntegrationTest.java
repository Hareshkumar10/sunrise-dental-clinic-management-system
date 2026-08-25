package sunrise.dental.clinic.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class DashboardServiceIntegrationTest {

    private final DashboardService service = new DashboardService();

    @Test
    void seededDashboardSummaryAndScheduleLoad() throws Exception {
        DashboardService.DashboardData dashboard = service.load(LocalDate.of(2026, 8, 22));

        assertEquals(4, dashboard.summary().appointmentCount());
        assertTrue(dashboard.summary().patientCount() >= 5);
        assertEquals(4, dashboard.schedule().size());
        assertEquals("APT-1024", dashboard.schedule().getFirst().appointmentNumber());
    }

    @Test
    void currentDashboardReturnsNonNullTotals() throws Exception {
        DashboardService.DashboardData dashboard = service.load(LocalDate.now());

        assertNotNull(dashboard.summary().revenue());
        assertTrue(dashboard.summary().appointmentCount() >= 0);
        assertTrue(dashboard.summary().pendingPaymentCount() >= 0);
    }
}
