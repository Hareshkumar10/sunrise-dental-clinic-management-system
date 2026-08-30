package sunrise.dental.clinic.service;

/** Holds the authenticated user for the current desktop application session. */
public final class SessionContext {

    private static long userId;
    private static String username;
    private static String email;
    private static String fullName;
    private static String role;

    private SessionContext() {}

    public static synchronized void start(AccountService.Account account) {
        if (account == null) {
            throw new IllegalArgumentException("An authenticated account is required.");
        }
        userId = account.getUserId();
        username = account.getUsername();
        email = account.getEmail();
        fullName = account.getFullName();
        role = account.getRole();
    }

    public static synchronized long requireUserId() {
        if (userId <= 0) {
            throw new IllegalStateException("No authenticated user session is available.");
        }
        return userId;
    }

    public static synchronized Long getUserIdOrNull() {
        return userId > 0 ? userId : null;
    }

    public static synchronized String getFullName() {
        return fullName;
    }

    public static synchronized String getUsername() { return username; }

    public static synchronized String getEmail() { return email; }

    public static synchronized String getRole() {
        return role;
    }

    public static synchronized void clear() {
        userId = 0;
        username = null;
        email = null;
        fullName = null;
        role = null;
    }
}
