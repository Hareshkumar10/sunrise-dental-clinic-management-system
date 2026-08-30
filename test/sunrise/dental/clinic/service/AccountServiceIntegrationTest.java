package sunrise.dental.clinic.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AccountServiceIntegrationTest {
    static {
        System.setProperty("AUDIT_ENABLED", "false");
    }

    private final AccountService service = AccountService.getInstance();

    @Test
    void defaultAdministratorCanLogin() {
        AccountService.LoginResult result = service.login("admin", "Admin@123");
        assertTrue(result.isSuccessful(), result.getMessage());
        assertEquals("Administrator", result.getAccount().getRole());
        assertEquals(AccountService.Status.ACTIVE, result.getAccount().getStatus());
    }

    @Test
    void invalidPasswordIsRejected() {
        AccountService.LoginResult result = service.login("admin", "not-the-password");
        assertFalse(result.isSuccessful());
        assertEquals("Invalid username or password.", result.getMessage());
    }

    @Test
    void seededStaffAccountCanLogin() {
        AccountService.LoginResult result = service.login("rperera", "Welcome@123");
        assertTrue(result.isSuccessful(), result.getMessage());
        assertEquals("Receptionist", result.getAccount().getRole());
    }

    @Test
    void databaseAccountsAndPendingRequestsLoad() {
        assertFalse(service.getAccounts().isEmpty());
        assertNotNull(service.getPendingAccounts());
        for (AccountService.Account account : service.getPendingAccounts()) {
            assertEquals(AccountService.Status.PENDING, account.getStatus());
        }
    }
}
