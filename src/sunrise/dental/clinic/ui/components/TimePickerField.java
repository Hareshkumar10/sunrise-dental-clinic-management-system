package sunrise.dental.clinic.ui.components;

import java.awt.Cursor;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalTime;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

/** A simple time field that prevents manual time typing. */
public class TimePickerField extends JTextField {

    private LocalTime selectedTime = LocalTime.of(9, 0);
    private boolean timeSelectionEnabled = true;

    public TimePickerField() {
        super.setEditable(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setToolTipText("Click to choose a time");
        updateText();
        addMouseListener(
                new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent event) {
                        if (timeSelectionEnabled) {
                            showTimePicker();
                        }
                    }
                });
    }

    public LocalTime getTime() {
        return selectedTime;
    }

    public void setTime(LocalTime time) {
        selectedTime = time == null ? LocalTime.of(9, 0) : time.withSecond(0).withNano(0);
        updateText();
    }

    @Override
    public void setEditable(boolean editable) {
        timeSelectionEnabled = editable;
        super.setEditable(false);
        setEnabled(editable);
    }

    private void showTimePicker() {
        JSpinner hourSpinner = new JSpinner(new SpinnerNumberModel(selectedTime.getHour(), 0, 23, 1));
        JSpinner minuteSpinner = new JSpinner(new SpinnerNumberModel(selectedTime.getMinute(), 0, 59, 5));
        JPanel panel = new JPanel(new GridLayout(2, 2, 8, 8));
        panel.add(new JLabel("Hour (0-23)"));
        panel.add(hourSpinner);
        panel.add(new JLabel("Minute"));
        panel.add(minuteSpinner);

        int answer = JOptionPane.showConfirmDialog(
                this, panel, "Select time", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (answer == JOptionPane.OK_OPTION) {
            int hour = (Integer) hourSpinner.getValue();
            int minute = (Integer) minuteSpinner.getValue();
            setTime(LocalTime.of(hour, minute));
        }
    }

    private void updateText() {
        super.setText(String.format("%02d:%02d", selectedTime.getHour(), selectedTime.getMinute()));
    }
}
