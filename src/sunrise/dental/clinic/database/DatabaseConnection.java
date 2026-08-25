package sunrise.dental.clinic.database;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/** Provides JDBC connections to the Sunrise Dental Clinic MySQL database. */
public final class DatabaseConnection {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/sunrise_dental_clinic"
                    + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Colombo";
    private static final String DEFAULT_USER = "root";
    private static final Path CONFIG_FILE = Path.of("config", "application.properties");
    private static final Properties LOCAL_CONFIG = loadLocalConfig();

    private DatabaseConnection() {}

    public static Connection getConnection() throws SQLException {
        String url = getSetting("DB_URL", DEFAULT_URL);
        String user = getSetting("DB_USER", DEFAULT_USER);
        String password = getSetting("DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }

    private static String getSetting(String name, String defaultValue) {
        String systemValue = System.getProperty(name);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }

        String environmentValue = System.getenv(name);
        if (environmentValue != null && !environmentValue.isBlank()) {
            return environmentValue;
        }

        String fileValue = LOCAL_CONFIG.getProperty(name);
        if (fileValue != null && !fileValue.isBlank()) {
            return fileValue.trim();
        }
        return defaultValue;
    }

    private static Properties loadLocalConfig() {
        Properties properties = new Properties();
        if (!Files.isRegularFile(CONFIG_FILE)) {
            return properties;
        }

        try (InputStream input = Files.newInputStream(CONFIG_FILE)) {
            properties.load(input);
            return properties;
        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Database configuration could not be loaded.", exception);
        }
    }

    public static void main(String[] args) {
        String sql =
                "SELECT DATABASE() AS database_name, VERSION() AS server_version, 1 AS"
                        + " connection_test";

        try (Connection connection = getConnection();
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(sql)) {

            if (result.next() && result.getInt("connection_test") == 1) {
                System.out.println("MySQL connection successful.");
                System.out.println("Database: " + result.getString("database_name"));
                System.out.println("Server version: " + result.getString("server_version"));
            } else {
                System.err.println("MySQL connection test returned an unexpected result.");
                System.exit(1);
            }
        } catch (SQLException exception) {
            System.err.println("MySQL connection failed: " + exception.getMessage());
            System.exit(1);
        }
    }
}
