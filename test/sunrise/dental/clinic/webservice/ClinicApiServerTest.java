package sunrise.dental.clinic.webservice;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

class ClinicApiServerTest {

    private ClinicApiServer server;
    private ClinicApiClient client;

    @BeforeEach
    void startServer() throws Exception {
        System.setProperty("API_KEY", "test-api-key");
        server = new ClinicApiServer(0);
        server.start();
        client = new ClinicApiClient("http://localhost:" + server.getPort(), "test-api-key");
    }

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.stop();
        }
        System.clearProperty("API_KEY");
    }

    @Test
    void healthEndpointShowsServiceIsRunning() throws Exception {
        String response = client.health();
        assertTrue(response.contains("\"status\":\"UP\""));
    }

    @Test
    void appointmentEndpointReturnsSeededAppointment() throws Exception {
        String response = client.findAppointment("APT-1024");
        assertTrue(response.contains("\"appointmentNumber\":\"APT-1024\""));
        assertTrue(response.contains("\"patientName\""));
    }

    @Test
    void appointmentEndpointRejectsIncorrectApiKey() {
        ClinicApiClient unauthorized =
                new ClinicApiClient("http://localhost:" + server.getPort(), "wrong-key");
        IOException exception =
                assertThrows(IOException.class, () -> unauthorized.findAppointment("APT-1024"));
        assertTrue(exception.getMessage().contains("HTTP 401"));
    }
}
