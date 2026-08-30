package sunrise.dental.clinic.webservice;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Reads the settings used by the clinic web service. */
public final class ApiSettings {

    private static final Path CONFIG_FILE = Path.of("config", "application.properties");
    private static final Properties FILE_SETTINGS = loadFileSettings();

    private ApiSettings() {}

    public static String apiKey() {
        return setting("API_KEY", "change-this-api-key");
    }

    public static int port() {
        try {
            return Integer.parseInt(setting("API_PORT", "8080"));
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("API_PORT must be a number.");
        }
    }

    private static String setting(String name, String defaultValue) {
        String value = System.getProperty(name);
        if (value == null || value.isBlank()) {
            value = System.getenv(name);
        }
        if (value == null || value.isBlank()) {
            value = FILE_SETTINGS.getProperty(name);
        }
        return value == null || value.isBlank() ? defaultValue : value.trim();
    }

    private static Properties loadFileSettings() {
        Properties settings = new Properties();
        if (!Files.isRegularFile(CONFIG_FILE)) {
            return settings;
        }
        try (InputStream input = Files.newInputStream(CONFIG_FILE)) {
            settings.load(input);
            return settings;
        } catch (IOException exception) {
            throw new IllegalStateException("API settings could not be loaded.", exception);
        }
    }
}
