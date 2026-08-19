package com.hareshkumar.sunrisedental.domain;

import com.hareshkumar.sunrisedental.domain.validation.DomainValidation;
import java.math.BigDecimal;

public final class BillItem {
    private final Long id;
    private final Long treatmentId;
    private final String description;
    private final int quantity;
    private final BigDecimal unitPrice;

    public BillItem(Long id, Long treatmentId, String description, int quantity, BigDecimal unitPrice) {
        if (quantity < 1 || quantity > 100) {
            throw new IllegalArgumentException("Quantity must be between 1 and 100");
        }
        this.id = id;
        this.treatmentId = treatmentId;
        this.description = DomainValidation.required(description, "Bill item description", 180);
        this.quantity = quantity;
        this.unitPrice = DomainValidation.money(unitPrice, "Unit price");
    }

    public BigDecimal getLineTotal() { return unitPrice.multiply(BigDecimal.valueOf(quantity)); }
    public Long getId() { return id; }
    public Long getTreatmentId() { return treatmentId; }
    public String getDescription() { return description; }
    public int getQuantity() { return quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
}
