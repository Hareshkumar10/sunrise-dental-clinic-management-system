package sunrise.dental.clinic.webservice;

/** Starts the REST service as a separate Java process. */
public final class ClinicApiServerMain {

    private ClinicApiServerMain() {}

    public static void main(String[] args) {
        try {
            ClinicApiServer server = new ClinicApiServer(ApiSettings.port());
            server.start();
            System.out.println("Sunrise Dental Clinic API started on port " + server.getPort());
            System.out.println("Health check: http://localhost:" + server.getPort() + "/api/health");
        } catch (Exception exception) {
            System.err.println("Clinic API could not start: " + exception.getMessage());
            System.exit(1);
        }
    }
}
