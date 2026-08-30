package sunrise.dental.clinic.service;

/** Performs simple role checks before protected database operations. */
public final class AccessControl {
    private AccessControl() {}

    public static void requireRole(String... allowedRoles) {
        String currentRole = SessionContext.getRole();
        for (String allowedRole : allowedRoles) {
            if (allowedRole.equalsIgnoreCase(currentRole)) return;
        }
        throw new IllegalStateException("You do not have permission to perform this action.");
    }
}
