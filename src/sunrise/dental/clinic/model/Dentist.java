package sunrise.dental.clinic.model;

import java.math.BigDecimal;

/** Stores one dentist record used by the dentist management screen. */
public final class Dentist {
    private final long id;
    private final String code;
    private final String fullName;
    private final String specialization;
    private final String registrationNumber;
    private final String contactNumber;
    private final String email;
    private final BigDecimal consultationFee;
    private final boolean active;

    public Dentist(
            long id,
            String code,
            String fullName,
            String specialization,
            String registrationNumber,
            String contactNumber,
            String email,
            BigDecimal consultationFee,
            boolean active) {
        this.id = id;
        this.code = code;
        this.fullName = fullName;
        this.specialization = specialization;
        this.registrationNumber = registrationNumber;
        this.contactNumber = contactNumber;
        this.email = email;
        this.consultationFee = consultationFee;
        this.active = active;
    }

    public long getId() { return id; }
    public String getCode() { return code; }
    public String getFullName() { return fullName; }
    public String getSpecialization() { return specialization; }
    public String getRegistrationNumber() { return registrationNumber; }
    public String getContactNumber() { return contactNumber; }
    public String getEmail() { return email; }
    public BigDecimal getConsultationFee() { return consultationFee; }
    public boolean isActive() { return active; }
}
