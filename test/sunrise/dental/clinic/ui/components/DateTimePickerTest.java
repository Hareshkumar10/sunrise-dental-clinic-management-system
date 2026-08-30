package sunrise.dental.clinic.ui.components;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;

class DateTimePickerTest {

    @Test
    void datePickerStoresSelectedDate() {
        DatePickerField field = new DatePickerField();
        LocalDate date = LocalDate.of(2026, 9, 5);

        field.setDate(date);

        assertEquals(date, field.getDate());
        assertEquals("2026-09-05", field.getText());
    }

    @Test
    void datePickerCanClearOptionalDate() {
        DatePickerField field = new DatePickerField();
        field.setDate(LocalDate.now());

        field.clearDate();

        assertNull(field.getDate());
        assertEquals("", field.getText());
    }

    @Test
    void timePickerStoresSelectedTime() {
        TimePickerField field = new TimePickerField();

        field.setTime(LocalTime.of(14, 30));

        assertEquals(LocalTime.of(14, 30), field.getTime());
        assertEquals("14:30", field.getText());
    }
}
