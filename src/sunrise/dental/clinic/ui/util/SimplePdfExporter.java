package sunrise.dental.clinic.ui.util;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JTable;

/** Creates a basic text PDF report without requiring an additional library. */
public final class SimplePdfExporter {
    private static final int LINES_PER_PAGE = 48;

    private SimplePdfExporter() {}

    public static void export(Path outputFile, String title, JTable table) throws IOException {
        List<String> lines = tableLines(title, table);
        List<List<String>> pages = splitPages(lines);
        int fontObject = 3 + pages.size() * 2;
        List<String> objects = new ArrayList<>();
        objects.add("<< /Type /Catalog /Pages 2 0 R >>");

        StringBuilder kids = new StringBuilder();
        for (int page = 0; page < pages.size(); page++) {
            kids.append(3 + page * 2).append(" 0 R ");
        }
        objects.add("<< /Type /Pages /Kids [" + kids + "] /Count " + pages.size() + " >>");

        for (int page = 0; page < pages.size(); page++) {
            int contentObject = 4 + page * 2;
            objects.add("<< /Type /Page /Parent 2 0 R /MediaBox [0 0 595 842] "
                    + "/Resources << /Font << /F1 " + fontObject + " 0 R >> >> "
                    + "/Contents " + contentObject + " 0 R >>");
            String content = pageContent(pages.get(page));
            objects.add("<< /Length " + content.getBytes(StandardCharsets.ISO_8859_1).length
                    + " >>\nstream\n" + content + "\nendstream");
        }
        objects.add("<< /Type /Font /Subtype /Type1 /BaseFont /Helvetica >>");
        writePdf(outputFile, objects);
    }

    private static List<String> tableLines(String title, JTable table) {
        List<String> lines = new ArrayList<>();
        lines.add("Sunrise Dental Clinic");
        lines.add(title);
        lines.add("");
        StringBuilder headings = new StringBuilder();
        for (int column = 0; column < table.getColumnCount(); column++) {
            if (column > 0) headings.append(" | ");
            headings.append(table.getColumnName(column));
        }
        lines.add(headings.toString());
        lines.add("------------------------------------------------------------");
        for (int row = 0; row < table.getRowCount(); row++) {
            StringBuilder text = new StringBuilder();
            for (int column = 0; column < table.getColumnCount(); column++) {
                if (column > 0) text.append(" | ");
                Object value = table.getValueAt(row, column);
                text.append(value == null ? "" : value.toString());
            }
            lines.add(text.toString());
        }
        return lines;
    }

    private static List<List<String>> splitPages(List<String> lines) {
        List<List<String>> pages = new ArrayList<>();
        for (int start = 0; start < lines.size(); start += LINES_PER_PAGE) {
            pages.add(new ArrayList<>(lines.subList(start,
                    Math.min(start + LINES_PER_PAGE, lines.size()))));
        }
        if (pages.isEmpty()) pages.add(List.of("Sunrise Dental Clinic", "No report data"));
        return pages;
    }

    private static String pageContent(List<String> lines) {
        StringBuilder content = new StringBuilder("BT\n/F1 11 Tf\n45 800 Td\n14 TL\n");
        for (String line : lines) {
            content.append('(').append(escape(limit(line, 90))).append(") Tj\nT*\n");
        }
        content.append("ET");
        return content.toString();
    }

    private static String limit(String text, int maximum) {
        String clean = text == null ? "" : text.replace('\u2022', '-').replace('\u2014', '-');
        return clean.length() <= maximum ? clean : clean.substring(0, maximum - 3) + "...";
    }

    private static String escape(String text) {
        return text.replace("\\", "\\\\").replace("(", "\\(").replace(")", "\\)");
    }

    private static void writePdf(Path outputFile, List<String> objects) throws IOException {
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        write(output, "%PDF-1.4\n");
        List<Integer> offsets = new ArrayList<>();
        offsets.add(0);
        for (int index = 0; index < objects.size(); index++) {
            offsets.add(output.size());
            write(output, (index + 1) + " 0 obj\n" + objects.get(index) + "\nendobj\n");
        }
        int crossReference = output.size();
        write(output, "xref\n0 " + (objects.size() + 1) + "\n");
        write(output, "0000000000 65535 f \n");
        for (int index = 1; index < offsets.size(); index++) {
            write(output, String.format("%010d 00000 n \n", offsets.get(index)));
        }
        write(output, "trailer\n<< /Size " + (objects.size() + 1)
                + " /Root 1 0 R >>\nstartxref\n" + crossReference + "\n%%EOF\n");
        Files.write(outputFile, output.toByteArray());
    }

    private static void write(ByteArrayOutputStream output, String value) throws IOException {
        output.write(value.getBytes(StandardCharsets.ISO_8859_1));
    }
}
