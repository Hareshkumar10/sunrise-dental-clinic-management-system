package sunrise.dental.clinic.service;

import sunrise.dental.clinic.dao.TreatmentDao;
import sunrise.dental.clinic.model.Treatment;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/** Validates treatment details and calls the treatment DAO. */
public final class TreatmentService {
    private final TreatmentDao treatmentDao = new TreatmentDao();

    public List<Treatment> findAll(String searchText) throws SQLException {
        return treatmentDao.findAll(searchText);
    }

    public Treatment save(Treatment treatment) throws SQLException {
        AccessControl.requireRole("Administrator");
        validate(treatment);
        if (treatment.getId() == 0) return treatmentDao.insert(treatment);
        treatmentDao.update(treatment);
        return treatment;
    }

    public void setActive(Treatment treatment, boolean active) throws SQLException {
        AccessControl.requireRole("Administrator");
        if (treatment == null) throw new IllegalArgumentException("Select a treatment first.");
        treatmentDao.setActive(treatment.getId(), active);
    }

    private void validate(Treatment treatment) {
        if (treatment == null) throw new IllegalArgumentException("Treatment details are required.");
        required(treatment.getCode(), "Treatment code", 20);
        required(treatment.getName(), "Treatment name", 100);
        if (treatment.getDescription() != null && treatment.getDescription().trim().length() > 255)
            throw new IllegalArgumentException("Description must not exceed 255 characters.");
        BigDecimal fee = treatment.getStandardFee();
        if (fee == null || fee.signum() < 0)
            throw new IllegalArgumentException("Standard fee cannot be negative.");
        if (treatment.getEstimatedMinutes() < 5 || treatment.getEstimatedMinutes() > 480)
            throw new IllegalArgumentException("Duration must be between 5 and 480 minutes.");
    }

    private void required(String value, String name, int maximum) {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException(name + " is required.");
        if (value.trim().length() > maximum)
            throw new IllegalArgumentException(name + " must not exceed " + maximum + " characters.");
    }
}
