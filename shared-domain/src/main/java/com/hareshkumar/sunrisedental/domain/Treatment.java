package com.hareshkumar.sunrisedental.domain;

import com.hareshkumar.sunrisedental.domain.validation.DomainValidation;
import java.math.BigDecimal;

public final class Treatment {
    private final Long id;
    private final String treatmentCode;
    private final String treatmentName;
    private final String description;
    private final BigDecimal standardFee;
    private final int estimatedMinutes;
    private final boolean active;

    public Treatment(Long id, String treatmentCode, String treatmentName, String description,
                     BigDecimal standardFee, int estimatedMinutes, boolean active) {
        if (estimatedMinutes < 5 || estimatedMinutes > 480) {
            throw new IllegalArgumentException("Estimated duration must be between 5 and 480 minutes");
        }
        this.id = id;
        this.treatmentCode = DomainValidation.required(treatmentCode, "Treatment code", 20);
        this.treatmentName = DomainValidation.required(treatmentName, "Treatment name", 120);
        this.description = DomainValidation.optional(description, "Description", 500);
        this.standardFee = DomainValidation.money(standardFee, "Standard fee");
        this.estimatedMinutes = estimatedMinutes;
        this.active = active;
    }

    public Long getId() { return id; }
    public String getTreatmentCode() { return treatmentCode; }
    public String getTreatmentName() { return treatmentName; }
    public String getDescription() { return description; }
    public BigDecimal getStandardFee() { return standardFee; }
    public int getEstimatedMinutes() { return estimatedMinutes; }
    public boolean isActive() { return active; }
}
