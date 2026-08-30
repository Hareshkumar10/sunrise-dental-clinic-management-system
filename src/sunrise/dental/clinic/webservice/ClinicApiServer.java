package sunrise.dental.clinic.webservice;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import sunrise.dental.clinic.model.Appointment;
import sunrise.dental.clinic.service.AppointmentService;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Provides basic REST endpoints for remote clinic integrations. */
public final class ClinicApiServer {

    private final HttpServer server;
    private final AppointmentService appointmentService;

    public ClinicApiServer(int port) throws IOException {
        server = HttpServer.create(new InetSocketAddress(port), 0);
        appointmentService = new AppointmentService();
        server.createContext("/api/health", this::handleHealth);
        server.createContext("/api/appointments", this::handleAppointment);
    }

    public void start() {
        server.start();
    }

    public void stop() {
        server.stop(0);
    }

    public int getPort() {
        return server.getAddress().getPort();
    }

    private void handleHealth(HttpExchange exchange) throws IOException {
        if (!isGet(exchange)) {
            send(exchange, 405, error("Only GET is allowed."));
            return;
        }
        send(exchange, 200, "{\"status\":\"UP\",\"service\":\"Sunrise Dental Clinic API\"}");
    }

    private void handleAppointment(HttpExchange exchange) throws IOException {
        if (!isGet(exchange)) {
            send(exchange, 405, error("Only GET is allowed."));
            return;
        }
        if (!authorized(exchange)) {
            send(exchange, 401, error("A valid X-API-Key header is required."));
            return;
        }

        String number = queryValues(exchange).get("number");
        if (number == null || number.isBlank()) {
            send(exchange, 400, error("The appointment number is required."));
            return;
        }

        try {
            Optional<Appointment> result = appointmentService.findByNumber(number);
            if (result.isEmpty()) {
                send(exchange, 404, error("Appointment was not found."));
                return;
            }
            send(exchange, 200, appointmentJson(result.get()));
        } catch (IllegalArgumentException exception) {
            send(exchange, 400, error(exception.getMessage()));
        } catch (SQLException exception) {
            send(exchange, 500, error("Appointment data could not be loaded."));
        }
    }

    private boolean isGet(HttpExchange exchange) {
        return "GET".equalsIgnoreCase(exchange.getRequestMethod());
    }

    private boolean authorized(HttpExchange exchange) {
        String suppliedKey = exchange.getRequestHeaders().getFirst("X-API-Key");
        return suppliedKey != null && suppliedKey.equals(ApiSettings.apiKey());
    }

    private Map<String, String> queryValues(HttpExchange exchange) {
        Map<String, String> values = new HashMap<>();
        String query = exchange.getRequestURI().getRawQuery();
        if (query == null || query.isBlank()) {
            return values;
        }
        for (String pair : query.split("&")) {
            String[] parts = pair.split("=", 2);
            String name = URLDecoder.decode(parts[0], StandardCharsets.UTF_8);
            String value = parts.length == 2
                    ? URLDecoder.decode(parts[1], StandardCharsets.UTF_8)
                    : "";
            values.put(name, value);
        }
        return values;
    }

    private String appointmentJson(Appointment appointment) {
        return "{"
                + "\"appointmentNumber\":\"" + json(appointment.appointmentNumber()) + "\","
                + "\"patientNumber\":\"" + json(appointment.patientNumber()) + "\","
                + "\"patientName\":\"" + json(appointment.patientName()) + "\","
                + "\"dentistName\":\"" + json(appointment.dentistName()) + "\","
                + "\"treatmentName\":\"" + json(appointment.treatmentName()) + "\","
                + "\"scheduledStart\":\"" + appointment.scheduledStart() + "\","
                + "\"status\":\"" + json(appointment.status()) + "\""
                + "}";
    }

    private String error(String message) {
        return "{\"error\":\"" + json(message) + "\"}";
    }

    private String json(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r");
    }

    private void send(HttpExchange exchange, int status, String body) throws IOException {
        byte[] data = body.getBytes(StandardCharsets.UTF_8);
        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(status, data.length);
        try (var output = exchange.getResponseBody()) {
            output.write(data);
        }
    }
}
