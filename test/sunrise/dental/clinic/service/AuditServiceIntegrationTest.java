package sunrise.dental.clinic.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import sunrise.dental.clinic.database.DatabaseConnection;
import sunrise.dental.clinic.model.AuditLog;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.time.LocalDate;

class AuditServiceIntegrationTest {

    private static final String TEST_ENTITY_ID = "AUDIT-INTEGRATION-TEST";

    @BeforeEach
    void startAdministratorSession() {
        AccountService.LoginResult login =
                AccountService.getInstance().login("admin", "Admin@123");
        assertTrue(login.isSuccessful(), login.getMessage());
        SessionContext.start(login.getAccount());
    }

    @AfterEach
    void clearSession() {
        SessionContext.clear();
    }

    @Test
    void auditEntryCanBeRecordedAndRead() throws Exception {
        String previousSetting = System.getProperty("AUDIT_ENABLED");
        System.setProperty("AUDIT_ENABLED", "true");

        try {
            AuditService service = AuditService.getInstance();
            service.recordForUser(
                    null, "TEST", "INTEGRATION_TEST", TEST_ENTITY_ID, "Verified audit persistence");

            AuditLog entry =
                    service.getRecent(100).stream()
                            .filter(item -> TEST_ENTITY_ID.equals(item.entityId()))
                            .findFirst()
                            .orElseThrow();

            assertEquals("TEST", entry.actionType());
            assertEquals("INTEGRATION_TEST", entry.entityType());
            assertEquals("Verified audit persistence", entry.summary());

            AuditLog filteredEntry =
                    service
                            .search(
                                    LocalDate.now(),
                                    LocalDate.now(),
                                    "",
                                    "TEST",
                                    "INTEGRATION_TEST",
                                    100)
                            .stream()
                            .filter(item -> TEST_ENTITY_ID.equals(item.entityId()))
                            .findFirst()
                            .orElseThrow();

            assertEquals(entry.id(), filteredEntry.id());
        } finally {
            removeTestEntry();
            if (previousSetting == null) {
                System.clearProperty("AUDIT_ENABLED");
            } else {
                System.setProperty("AUDIT_ENABLED", previousSetting);
            }
        }
    }

    private void removeTestEntry() throws Exception {
        String sql = "DELETE FROM audit_logs WHERE entity_id = ?";
        try (Connection connection = DatabaseConnection.getConnection();
                PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, TEST_ENTITY_ID);
            statement.executeUpdate();
        }
    }
}
