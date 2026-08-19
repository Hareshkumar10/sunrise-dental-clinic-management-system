package com.hareshkumar.sunrisedental.domain;

import com.hareshkumar.sunrisedental.domain.validation.DomainValidation;
import java.math.BigDecimal;
import java.util.List;

public final class Bill {
    private final Long id;
    private final String billNumber;
    private final Long appointmentId;
    private final BigDecimal consultationFee;
    private final BigDecimal discountAmount;
    private final BigDecimal amountPaid;
    private final PaymentStatus paymentStatus;
    private final PaymentMethod paymentMethod;
    private final Long issuedBy;
    private final List<BillItem> items;

    public Bill(Long id, String billNumber, Long appointmentId, BigDecimal consultationFee,
                BigDecimal discountAmount, BigDecimal amountPaid, PaymentStatus paymentStatus,
                PaymentMethod paymentMethod, Long issuedBy, List<BillItem> items) {
        if (appointmentId == null || issuedBy == null || paymentStatus == null) {
            throw new IllegalArgumentException("Appointment, issuer and payment status are required");
        }
        this.id = id;
        this.billNumber = DomainValidation.required(billNumber, "Bill number", 24);
        this.appointmentId = appointmentId;
        this.consultationFee = DomainValidation.money(consultationFee, "Consultation fee");
        this.discountAmount = DomainValidation.money(discountAmount, "Discount amount");
        this.amountPaid = DomainValidation.money(amountPaid, "Amount paid");
        this.paymentStatus = paymentStatus;
        this.paymentMethod = paymentMethod;
        this.issuedBy = issuedBy;
        this.items = items == null ? List.of() : List.copyOf(items);
        if (this.discountAmount.compareTo(this.consultationFee.add(getTreatmentSubtotal())) > 0) {
            throw new IllegalArgumentException("Discount cannot exceed the bill subtotal");
        }
        if (this.amountPaid.compareTo(getTotalAmount()) > 0) {
            throw new IllegalArgumentException("Amount paid cannot exceed total amount");
        }
    }

    public BigDecimal getTreatmentSubtotal() {
        return items.stream().map(BillItem::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add).setScale(2);
    }

    public BigDecimal getTotalAmount() {
        return consultationFee.add(getTreatmentSubtotal()).subtract(discountAmount).setScale(2);
    }

    public BigDecimal getBalanceDue() { return getTotalAmount().subtract(amountPaid).setScale(2); }
    public Long getId() { return id; }
    public String getBillNumber() { return billNumber; }
    public Long getAppointmentId() { return appointmentId; }
    public BigDecimal getConsultationFee() { return consultationFee; }
    public BigDecimal getDiscountAmount() { return discountAmount; }
    public BigDecimal getAmountPaid() { return amountPaid; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public Long getIssuedBy() { return issuedBy; }
    public List<BillItem> getItems() { return items; }
}
