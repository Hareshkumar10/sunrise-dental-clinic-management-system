package sunrise.dental.clinic.service;

import sunrise.dental.clinic.dao.DentistDao;
import sunrise.dental.clinic.model.Dentist;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import java.util.regex.Pattern;

/** Validates dentist details and calls the dentist DAO. */
public final class DentistService {
    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");
    private static final Pattern PHONE = Pattern.compile("^[0-9+() -]{7,20}$");
    private final DentistDao dentistDao = new DentistDao();

    public List<Dentist> findAll(String searchText) throws SQLException {
        return dentistDao.findAll(searchText);
    }

    public Dentist save(Dentist dentist) throws SQLException {
        AccessControl.requireRole("Administrator");
        validate(dentist);
        if (dentist.getId() == 0) return dentistDao.insert(dentist);
        dentistDao.update(dentist);
        return dentist;
    }

    public void setActive(Dentist dentist, boolean active) throws SQLException {
        AccessControl.requireRole("Administrator");
        if (dentist == null) throw new IllegalArgumentException("Select a dentist first.");
        dentistDao.setActive(dentist.getId(), active);
    }

    private void validate(Dentist dentist) {
        if (dentist == null) throw new IllegalArgumentException("Dentist details are required.");
        required(dentist.getCode(), "Dentist code", 20);
        required(dentist.getFullName(), "Dentist name", 100);
        optionalLength(dentist.getSpecialization(), "Specialization", 100);
        optionalLength(dentist.getRegistrationNumber(), "Registration number", 50);
        if (dentist.getContactNumber() != null && !dentist.getContactNumber().isBlank()
                && !PHONE.matcher(dentist.getContactNumber()).matches())
            throw new IllegalArgumentException("Enter a valid contact number.");
        if (dentist.getEmail() != null && !dentist.getEmail().isBlank()
                && !EMAIL.matcher(dentist.getEmail()).matches())
            throw new IllegalArgumentException("Enter a valid email address.");
        BigDecimal fee = dentist.getConsultationFee();
        if (fee == null || fee.signum() < 0)
            throw new IllegalArgumentException("Consultation fee cannot be negative.");
    }

    private void required(String value, String name, int maximum) {
        if (value == null || value.isBlank())
            throw new IllegalArgumentException(name + " is required.");
        optionalLength(value, name, maximum);
    }

    private void optionalLength(String value, String name, int maximum) {
        if (value != null && value.trim().length() > maximum)
            throw new IllegalArgumentException(name + " must not exceed " + maximum + " characters.");
    }
}
