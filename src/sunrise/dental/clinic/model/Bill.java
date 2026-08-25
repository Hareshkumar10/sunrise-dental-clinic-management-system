package sunrise.dental.clinic.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/** Invoice summary shown in the billing workspace. */
public record Bill(
        long id,
        String billNumber,
        long appointmentId,
        String appointmentNumber,
        String patientNumber,
        String patientName,
        BigDecimal consultationFee,
        BigDecimal treatmentSubtotal,
        BigDecimal discountAmount,
        BigDecimal totalAmount,
        BigDecimal amountPaid,
        String paymentStatus,
        String latestReceipt,
        LocalDateTime issuedAt) {

    public BigDecimal balance() {
        return totalAmount.subtract(amountPaid);
    }
}
