package sunrise.dental.clinic.ui.components;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/** A simple calendar field that prevents manual date typing. */
public class DatePickerField extends JTextField {

    private LocalDate selectedDate;
    private boolean dateSelectionEnabled = true;

    public DatePickerField() {
        super.setEditable(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setToolTipText("Click to choose a date");
        addMouseListener(
                new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent event) {
                        if (dateSelectionEnabled) {
                            showCalendar();
                        }
                    }
                });
    }

    public LocalDate getDate() {
        return selectedDate;
    }

    public void setDate(LocalDate date) {
        selectedDate = date;
        super.setText(date == null ? "" : date.toString());
    }

    public void clearDate() {
        setDate(null);
    }

    @Override
    public void setEditable(boolean editable) {
        dateSelectionEnabled = editable;
        super.setEditable(false);
        setEnabled(editable);
    }

    private void showCalendar() {
        Window owner = SwingUtilities.getWindowAncestor(this);
        JDialog dialog = new JDialog(owner, "Select date", JDialog.ModalityType.APPLICATION_MODAL);
        CalendarPanel calendar = new CalendarPanel(dialog);
        dialog.setContentPane(calendar);
        dialog.pack();
        dialog.setResizable(false);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private class CalendarPanel extends JPanel {
        private final JDialog dialog;
        private final JLabel monthLabel = new JLabel("", SwingConstants.CENTER);
        private final JPanel daysPanel = new JPanel(new GridLayout(0, 7, 4, 4));
        private YearMonth shownMonth;

        CalendarPanel(JDialog dialog) {
            this.dialog = dialog;
            shownMonth = YearMonth.from(selectedDate == null ? LocalDate.now() : selectedDate);
            setLayout(new BorderLayout(8, 8));
            setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
            add(createHeader(), BorderLayout.NORTH);
            add(daysPanel, BorderLayout.CENTER);
            add(createFooter(), BorderLayout.SOUTH);
            refreshDays();
        }

        private JPanel createHeader() {
            JPanel header = new JPanel(new BorderLayout(8, 0));
            JButton previousButton = new JButton("<");
            JButton nextButton = new JButton(">");
            previousButton.addActionListener(event -> changeMonth(-1));
            nextButton.addActionListener(event -> changeMonth(1));
            header.add(previousButton, BorderLayout.WEST);
            header.add(monthLabel, BorderLayout.CENTER);
            header.add(nextButton, BorderLayout.EAST);
            return header;
        }

        private JPanel createFooter() {
            JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            JButton todayButton = new JButton("Today");
            JButton clearButton = new JButton("Clear");
            JButton cancelButton = new JButton("Cancel");
            todayButton.addActionListener(event -> chooseDate(LocalDate.now()));
            clearButton.addActionListener(event -> chooseDate(null));
            cancelButton.addActionListener(event -> dialog.dispose());
            footer.add(todayButton);
            footer.add(clearButton);
            footer.add(cancelButton);
            return footer;
        }

        private void changeMonth(int amount) {
            shownMonth = shownMonth.plusMonths(amount);
            refreshDays();
        }

        private void refreshDays() {
            daysPanel.removeAll();
            monthLabel.setText(shownMonth.getMonth() + " " + shownMonth.getYear());

            String[] headings = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
            for (String heading : headings) {
                daysPanel.add(new JLabel(heading, SwingConstants.CENTER));
            }

            LocalDate firstDay = shownMonth.atDay(1);
            int emptyCells = firstDay.getDayOfWeek().getValue() - DayOfWeek.MONDAY.getValue();
            for (int index = 0; index < emptyCells; index++) {
                daysPanel.add(new JLabel(""));
            }

            for (int day = 1; day <= shownMonth.lengthOfMonth(); day++) {
                LocalDate date = shownMonth.atDay(day);
                JButton dayButton = new JButton(String.valueOf(day));
                dayButton.addActionListener(event -> chooseDate(date));
                daysPanel.add(dayButton);
            }
            daysPanel.revalidate();
            daysPanel.repaint();
        }

        private void chooseDate(LocalDate date) {
            setDate(date);
            dialog.dispose();
        }
    }
}
