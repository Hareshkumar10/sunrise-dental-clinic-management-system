package sunrise.dental.clinic.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import sunrise.dental.clinic.model.Dentist;
import sunrise.dental.clinic.model.Treatment;

class ManagementValidationIntegrationTest {

    @AfterEach
    void clearSession() {
        SessionContext.clear();
    }

    @Test
    void dentistRequiresAName() {
        login("admin", "Admin@123");
        Dentist dentist = new Dentist(0, "DEN-TEST", "", null, null, null, null,
                new BigDecimal("1000.00"), true);
        assertThrows(IllegalArgumentException.class, () -> new DentistService().save(dentist));
    }

    @Test
    void treatmentDurationMustBeReasonable() {
        login("admin", "Admin@123");
        Treatment treatment = new Treatment(0, "TEST", "Test treatment", null,
                new BigDecimal("1000.00"), 0, true);
        assertThrows(IllegalArgumentException.class,
                () -> new TreatmentService().save(treatment));
    }

    @Test
    void receptionistCannotChangeTreatmentMasterData() {
        login("rperera", "Welcome@123");
        Treatment treatment = new Treatment(0, "TEST", "Test treatment", null,
                new BigDecimal("1000.00"), 30, true);
        assertThrows(IllegalStateException.class,
                () -> new TreatmentService().save(treatment));
    }

    private void login(String username, String password) {
        AccountService.LoginResult result = AccountService.getInstance().login(username, password);
        assertTrue(result.isSuccessful(), result.getMessage());
        SessionContext.start(result.getAccount());
    }
}
