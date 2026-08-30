package sunrise.dental.clinic.service;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

/** Checks the basic permissions used by the four application roles. */
class RoleAccessControlTest {

    @AfterEach
    void clearSession() {
        SessionContext.clear();
    }

    @Test
    void administratorCanManageUsersAndClinicSetup() {
        login("admin", "Admin@123");

        assertDoesNotThrow(() -> AccessControl.requireRole("Administrator"));
    }

    @Test
    void receptionistCanManagePatientsAndAppointments() {
        login("rperera", "Welcome@123");

        assertDoesNotThrow(
                () -> AccessControl.requireRole("Administrator", "Receptionist"));
    }

    @Test
    void receptionistCannotManageClinicalRecords() {
        login("rperera", "Welcome@123");

        assertThrows(
                IllegalStateException.class,
                () -> AccessControl.requireRole("Administrator", "Dentist"));
    }

    @Test
    void dentistCanManageClinicalRecords() {
        login("dsilva", "Welcome@123");

        assertDoesNotThrow(() -> AccessControl.requireRole("Administrator", "Dentist"));
    }

    @Test
    void dentistCannotManageUserAccounts() {
        login("dsilva", "Welcome@123");

        assertThrows(
                IllegalStateException.class,
                () -> AccessControl.requireRole("Administrator"));
    }

    @Test
    void cashierCanManagePayments() {
        login("kfernando", "Welcome@123");

        assertDoesNotThrow(
                () -> AccessControl.requireRole("Administrator", "Cashier"));
    }

    @Test
    void cashierCannotManagePatients() {
        login("kfernando", "Welcome@123");

        assertThrows(
                IllegalStateException.class,
                () ->
                        AccessControl.requireRole(
                                "Administrator", "Receptionist", "Dentist"));
    }

    @Test
    void protectedActionFailsWithoutLogin() {
        SessionContext.clear();

        assertThrows(
                IllegalStateException.class,
                () -> AccessControl.requireRole("Administrator"));
    }

    private void login(String username, String password) {
        AccountService.LoginResult result =
                AccountService.getInstance().login(username, password);
        assertTrue(result.isSuccessful(), result.getMessage());
        SessionContext.start(result.getAccount());
    }
}
