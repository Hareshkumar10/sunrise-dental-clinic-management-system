package sunrise.dental.clinic.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Stores one invoice shown in the billing panel. */
public class Bill {
    private final long id;
    private final String billNumber;
    private final long appointmentId;
    private final String appointmentNumber;
    private final String patientNumber;
    private final String patientName;
    private final BigDecimal consultationFee;
    private final BigDecimal treatmentSubtotal;
    private final BigDecimal discountAmount;
    private final BigDecimal totalAmount;
    private final BigDecimal amountPaid;
    private final String paymentStatus;
    private final String latestReceipt;
    private final LocalDateTime issuedAt;

    public Bill(
            long id, String billNumber, long appointmentId, String appointmentNumber,
            String patientNumber, String patientName, BigDecimal consultationFee,
            BigDecimal treatmentSubtotal, BigDecimal discountAmount, BigDecimal totalAmount,
            BigDecimal amountPaid, String paymentStatus, String latestReceipt,
            LocalDateTime issuedAt) {
        this.id = id;
        this.billNumber = billNumber;
        this.appointmentId = appointmentId;
        this.appointmentNumber = appointmentNumber;
        this.patientNumber = patientNumber;
        this.patientName = patientName;
        this.consultationFee = consultationFee;
        this.treatmentSubtotal = treatmentSubtotal;
        this.discountAmount = discountAmount;
        this.totalAmount = totalAmount;
        this.amountPaid = amountPaid;
        this.paymentStatus = paymentStatus;
        this.latestReceipt = latestReceipt;
        this.issuedAt = issuedAt;
    }

    public long id() { return id; }
    public String billNumber() { return billNumber; }
    public long appointmentId() { return appointmentId; }
    public String appointmentNumber() { return appointmentNumber; }
    public String patientNumber() { return patientNumber; }
    public String patientName() { return patientName; }
    public BigDecimal consultationFee() { return consultationFee; }
    public BigDecimal treatmentSubtotal() { return treatmentSubtotal; }
    public BigDecimal discountAmount() { return discountAmount; }
    public BigDecimal totalAmount() { return totalAmount; }
    public BigDecimal amountPaid() { return amountPaid; }
    public String paymentStatus() { return paymentStatus; }
    public String latestReceipt() { return latestReceipt; }
    public LocalDateTime issuedAt() { return issuedAt; }

    public BigDecimal balance() {
        return totalAmount.subtract(amountPaid);
    }
}
