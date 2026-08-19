package com.hareshkumar.sunrisedental.domain;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import org.junit.jupiter.api.Test;

class DomainModelTest {
    @Test
    void patientRejectsFutureDateOfBirth() {
        assertThrows(IllegalArgumentException.class, () -> new Patient(null, "P-001", "Nimal", "Perera",
                LocalDate.now().plusDays(1), Gender.MALE, "10 Main Road", null, "Colombo",
                "0771234567", null, null, null, null, true));
    }

    @Test
    void appointmentDetectsDentistScheduleOverlap() {
        LocalDateTime start = LocalDateTime.of(2026, 8, 20, 9, 0);
        Appointment first = appointment("A-001", 5L, start, start.plusMinutes(30));
        Appointment second = appointment("A-002", 5L, start.plusMinutes(15), start.plusMinutes(45));
        assertTrue(first.overlaps(second));
    }

    @Test
    void appointmentsForDifferentDentistsDoNotOverlap() {
        LocalDateTime start = LocalDateTime.of(2026, 8, 20, 9, 0);
        Appointment first = appointment("A-001", 5L, start, start.plusMinutes(30));
        Appointment second = appointment("A-002", 6L, start, start.plusMinutes(30));
        assertFalse(first.overlaps(second));
    }

    @Test
    void billCalculatesSubtotalTotalAndBalance() {
        Bill bill = new Bill(null, "B-001", 1L, new BigDecimal("2500"), new BigDecimal("500"),
                new BigDecimal("4000"), PaymentStatus.PARTIALLY_PAID, PaymentMethod.CARD, 1L,
                List.of(new BillItem(null, 1L, "Cleaning", 1, new BigDecimal("6500"))));
        assertEquals(new BigDecimal("6500.00"), bill.getTreatmentSubtotal());
        assertEquals(new BigDecimal("8500.00"), bill.getTotalAmount());
        assertEquals(new BigDecimal("4500.00"), bill.getBalanceDue());
    }

    @Test
    void billRejectsOverpayment() {
        assertThrows(IllegalArgumentException.class, () -> new Bill(null, "B-002", 1L,
                new BigDecimal("1000"), BigDecimal.ZERO, new BigDecimal("1001"),
                PaymentStatus.PAID, PaymentMethod.CASH, 1L, List.of()));
    }

    @Test
    void validationRejectsInvalidEmailAndPhone() {
        assertThrows(IllegalArgumentException.class, () -> new Patient(null, "P-002", "Saman", "Silva",
                null, null, "20 Lake Road", null, "Colombo", "abc", "invalid-email",
                null, null, null, true));
    }

    @Test
    void roleMapsToCorrectPermissionTier() {
        assertEquals(PermissionTier.ADMINISTRATOR, PermissionTier.fromRole(RoleCode.ADMIN));
        assertEquals(PermissionTier.STANDARD, PermissionTier.fromRole(RoleCode.DENTIST));
        assertEquals(PermissionTier.STANDARD, PermissionTier.fromRole(RoleCode.RECEPTIONIST));
    }

    @Test
    void suspendedUserCannotLogin() {
        UserAccount account = new UserAccount(1L, RoleCode.RECEPTIONIST, "reception", "hashed-password",
                "Reception User", "reception@example.com", "0771234567", true, true,
                AccountStatus.SUSPENDED, 0, null);
        assertFalse(account.canLoginAt(LocalDateTime.now()));
    }

    private Appointment appointment(String number, Long dentistId, LocalDateTime start, LocalDateTime end) {
        return new Appointment(null, number, 1L, dentistId, 1L, start, end,
                AppointmentStatus.SCHEDULED, "Consultation", null, null, 1L);
    }
}
