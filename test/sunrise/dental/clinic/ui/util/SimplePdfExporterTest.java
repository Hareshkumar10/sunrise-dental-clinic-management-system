package sunrise.dental.clinic.ui.util;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JTable;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class SimplePdfExporterTest {
    @TempDir Path temporaryFolder;

    @Test
    void exportsAValidPdfFile() throws Exception {
        JTable table = new JTable(
                new Object[][] {{"APT-0001", "Completed"}},
                new String[] {"Appointment", "Status"});
        Path output = temporaryFolder.resolve("report.pdf");

        SimplePdfExporter.export(output, "Daily appointments", table);

        byte[] bytes = Files.readAllBytes(output);
        assertTrue(bytes.length > 100);
        assertTrue(new String(bytes, 0, 8).startsWith("%PDF-1.4"));
        assertTrue(new String(bytes).contains("%%EOF"));
    }
}
