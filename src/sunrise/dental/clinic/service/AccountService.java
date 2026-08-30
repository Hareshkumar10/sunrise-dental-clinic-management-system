package sunrise.dental.clinic.service;

import org.mindrot.jbcrypt.BCrypt;

import sunrise.dental.clinic.dao.AccountRequestDao;
import sunrise.dental.clinic.dao.UserDao;
import sunrise.dental.clinic.model.User;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.logging.*;

public final class AccountService {
    public enum Status {
        PENDING,
        ACTIVE,
        REJECTED,
        DISABLED,
        LOCKED
    }

    public static final class Account {
        private final String id, fullName, username, email, role;
        private final Status status;

        private Account(
                String id,
                String fullName,
                String username,
                String email,
                String role,
                Status status) {
            this.id = id;
            this.fullName = fullName;
            this.username = username;
            this.email = email;
            this.role = role;
            this.status = status;
        }

        public String getId() {
            return id;
        }

        public long getUserId() {
            return id.startsWith("USR-") ? Long.parseLong(id.substring(4)) : 0;
        }

        public String getFullName() {
            return fullName;
        }

        public String getUsername() {
            return username;
        }

        public String getEmail() {
            return email;
        }

        public String getRole() {
            return role;
        }

        public Status getStatus() {
            return status;
        }
    }

    public static final class LoginResult {
        private final Account account;
        private final String message;

        private LoginResult(Account account, String message) {
            this.account = account;
            this.message = message;
        }

        public boolean isSuccessful() {
            return account != null;
        }

        public Account getAccount() {
            return account;
        }

        public String getMessage() {
            return message;
        }
    }

    private static final Logger LOGGER = Logger.getLogger(AccountService.class.getName());
    private static final AccountService INSTANCE = new AccountService();
    private final UserDao users = new UserDao();
    private final AccountRequestDao requests = new AccountRequestDao();

    private AccountService() {
        try {
            users.ensureDefaultAdministrator(BCrypt.hashpw("Admin@123", BCrypt.gensalt(12)));
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Default administrator could not be verified", e);
        }
    }

    public static AccountService getInstance() {
        return INSTANCE;
    }

    public synchronized String requestAccount(
            String name, String username, String email, String password, String role) {
        try {
            if (requests.usernameOrEmailExists(username, email))
                return "That username or email address is already registered.";
            long requestId =
                    requests.create(
                            name,
                            username,
                            email,
                            BCrypt.hashpw(password, BCrypt.gensalt(12)),
                            roleCode(role));
            AuditService.getInstance()
                    .recordForUser(
                            null,
                            "ACCOUNT_REQUEST",
                            "ACCOUNT_REQUEST",
                            requestId,
                            "Submitted account request for username " + username);
            return null;
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Account request failed", e);
            return "The account request could not be saved. Check the database connection.";
        }
    }

    public synchronized LoginResult login(String username, String password) {
        try {
            User user = users.findByUsername(username).orElse(null);
            if (user == null) {
                AuditService.getInstance()
                        .recordForUser(
                                null,
                                "LOGIN_FAILED",
                                "USER_ACCOUNT",
                                username,
                                "Login failed for an unknown username");
                return invalid();
            }
            if (user.lockedUntil() != null && user.lockedUntil().isAfter(LocalDateTime.now())) {
                auditLoginDenied(user, "Login denied because the account is temporarily locked");
                return new LoginResult(
                        null, "This account is temporarily locked. Try again later.");
            }
            if (user.lockedUntil() != null) {
                users.unlockExpiredAccount(user.id());
                user = users.findByUsername(username).orElseThrow();
            }
            if (!validHash(user.passwordHash()) || !BCrypt.checkpw(password, user.passwordHash())) {
                users.recordFailedLogin(user);
                auditLoginDenied(user, "Login failed because the password was incorrect");
                return invalid();
            }
            if (!user.active() || !"ACTIVE".equals(user.accountStatus())) {
                auditLoginDenied(user, "Login denied because the account is not active");
                return new LoginResult(null, statusMessage(user.accountStatus()));
            }
            users.recordSuccessfulLogin(user.id());
            AuditService.getInstance()
                    .recordForUser(
                            user.id(),
                            "LOGIN_SUCCESS",
                            "USER_ACCOUNT",
                            user.id(),
                            "Successful login for username " + user.username());
            return new LoginResult(account(user, Status.ACTIVE), null);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Login failed", e);
            return new LoginResult(null, "Login is unavailable. Check the database connection.");
        }
    }

    public synchronized void changeCurrentPassword(
            String currentPassword, String newPassword, String confirmedPassword) {
        if (currentPassword == null || currentPassword.isBlank())
            throw new IllegalArgumentException("Current password is required.");
        validatePassword(newPassword);
        if (!newPassword.equals(confirmedPassword))
            throw new IllegalArgumentException("New passwords do not match.");
        if (currentPassword.equals(newPassword))
            throw new IllegalArgumentException("New password must be different from the current password.");
        try {
            User user = users.findByUsername(SessionContext.getUsername())
                    .orElseThrow(() -> new IllegalStateException("The signed-in account was not found."));
            if (!BCrypt.checkpw(currentPassword, user.passwordHash()))
                throw new IllegalArgumentException("Current password is incorrect.");
            users.changeOwnPassword(user.id(), BCrypt.hashpw(newPassword, BCrypt.gensalt(12)));
            AuditService.getInstance().record("PASSWORD_CHANGED", "USER_ACCOUNT", user.id(),
                    "User changed their own password");
        } catch (SQLException exception) {
            throw new IllegalStateException("Password could not be changed. Check the database connection.");
        }
    }

    public synchronized List<Account> getPendingAccounts() {
        try {
            List<Account> result = new ArrayList<>();
            for (AccountRequestDao.AccountRequest r : requests.findPending())
                result.add(
                        new Account(
                                id("REQ", r.id()),
                                r.fullName(),
                                r.username(),
                                r.email(),
                                displayRole(r.requestedRoleCode()),
                                Status.PENDING));
            return Collections.unmodifiableList(result);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Pending accounts could not be loaded", e);
            return List.of();
        }
    }

    public synchronized List<Account> getAccounts() {
        try {
            List<Account> result = new ArrayList<>();
            for (User user : users.findAll()) result.add(account(user, status(user)));
            return Collections.unmodifiableList(result);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Accounts could not be loaded", e);
            return List.of();
        }
    }

    public synchronized void approve(String id, String role) {
        AccessControl.requireRole("Administrator");
        try {
            requests.approve(number(id), roleCode(role), users);
            AuditService.getInstance()
                    .record(
                            "APPROVE",
                            "ACCOUNT_REQUEST",
                            id,
                            "Approved account request with role " + role);
        } catch (SQLException | IllegalArgumentException e) {
            LOGGER.log(Level.SEVERE, "Approval failed", e);
            throw new IllegalStateException(
                    "The account could not be approved: " + e.getMessage(), e);
        }
    }

    public synchronized void reject(String id) {
        AccessControl.requireRole("Administrator");
        try {
            requests.reject(number(id), users);
            AuditService.getInstance()
                    .record("REJECT", "ACCOUNT_REQUEST", id, "Rejected account request");
        } catch (SQLException | IllegalArgumentException e) {
            LOGGER.log(Level.SEVERE, "Rejection failed", e);
            throw new IllegalStateException(
                    "The account request could not be rejected: " + e.getMessage(), e);
        }
    }

    public synchronized void updateAccount(Account account, String fullName, String role) {
        AccessControl.requireRole("Administrator");
        try {
            if (fullName == null || fullName.isBlank())
                throw new IllegalArgumentException("Staff name is required.");
            users.updateAccount(account.getUserId(), fullName.trim(), roleCode(role));
            AuditService.getInstance()
                    .record(
                            "UPDATE",
                            "USER_ACCOUNT",
                            account.getUserId(),
                            "Updated account " + account.getUsername() + " with role " + role);
        } catch (SQLException | IllegalArgumentException e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    public synchronized void setAccountActive(Account account, boolean active) {
        AccessControl.requireRole("Administrator");
        if (account != null && account.getUserId() == SessionContext.requireUserId())
            throw new IllegalStateException("You cannot change the status of your own account.");
        try {
            users.setActive(account.getUserId(), active);
            AuditService.getInstance()
                    .record(
                            "STATUS_CHANGE",
                            "USER_ACCOUNT",
                            account.getUserId(),
                            (active ? "Activated account " : "Disabled account ")
                                    + account.getUsername());
        } catch (SQLException e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    public synchronized void resetPassword(Account account, String temporaryPassword) {
        AccessControl.requireRole("Administrator");
        if (account != null && account.getUserId() == SessionContext.requireUserId())
            throw new IllegalStateException("Use My Profile to change your own password.");
        try {
            users.resetPassword(
                    account.getUserId(), BCrypt.hashpw(temporaryPassword, BCrypt.gensalt(12)));
            AuditService.getInstance()
                    .record(
                            "PASSWORD_RESET",
                            "USER_ACCOUNT",
                            account.getUserId(),
                            "Reset password for account " + account.getUsername());
        } catch (SQLException e) {
            throw new IllegalStateException(e.getMessage(), e);
        }
    }

    private LoginResult invalid() {
        return new LoginResult(null, "Invalid username or password.");
    }

    private void auditLoginDenied(User user, String summary) {
        AuditService.getInstance()
                .recordForUser(
                        user.id(),
                        "LOGIN_FAILED",
                        "USER_ACCOUNT",
                        user.id(),
                        summary + ": " + user.username());
    }

    private boolean validHash(String hash) {
        return hash != null && hash.matches("^\\$2[ayb]\\$\\d{2}\\$.{53}$");
    }

    private void validatePassword(String password) {
        if (password == null || password.length() < 8)
            throw new IllegalArgumentException("Password must contain at least 8 characters.");
        if (!password.matches(".*[A-Z].*"))
            throw new IllegalArgumentException("Password must contain an uppercase letter.");
        if (!password.matches(".*[a-z].*"))
            throw new IllegalArgumentException("Password must contain a lowercase letter.");
        if (!password.matches(".*[0-9].*"))
            throw new IllegalArgumentException("Password must contain a number.");
    }

    private Account account(User u, Status s) {
        return new Account(
                id("USR", u.id()), u.fullName(), u.username(), u.email(), u.roleName(), s);
    }

    private Status status(User u) {
        if (!u.active()
                || Set.of("DEACTIVATED", "SUSPENDED", "DELETED").contains(u.accountStatus())) {
            return Status.DISABLED;
        }
        if ("LOCKED".equals(u.accountStatus())) {
            return Status.LOCKED;
        }
        return Status.ACTIVE;
    }

    private String statusMessage(String s) {
        if ("LOCKED".equals(s)) {
            return "This account is temporarily locked. Try again later.";
        }
        if ("PENDING_VERIFICATION".equals(s)) {
            return "Your account is awaiting administrator approval.";
        }
        return "This account is disabled. Contact the administrator.";
    }

    private String roleCode(String role) {
        if (role == null) {
            throw new IllegalArgumentException("Select an account role.");
        }

        String selectedRole = role.trim().toUpperCase(Locale.ROOT);
        if ("ADMIN".equals(selectedRole) || "ADMINISTRATOR".equals(selectedRole)) {
            return "ADMIN";
        }
        if ("RECEPTIONIST".equals(selectedRole)
                || "DENTIST".equals(selectedRole)
                || "CASHIER".equals(selectedRole)) {
            return selectedRole;
        }
        throw new IllegalArgumentException("Unknown account role: " + role);
    }

    private String displayRole(String code) {
        return "ADMIN".equals(code)
                ? "Administrator"
                : code.substring(0, 1) + code.substring(1).toLowerCase(Locale.ROOT);
    }

    private long number(String value) {
        int dash = value.indexOf('-');
        if (dash < 0) {
            throw new IllegalArgumentException("Invalid account request number.");
        }
        return Long.parseLong(value.substring(dash + 1));
    }

    private String id(String prefix, long value) {
        return String.format(Locale.ROOT, "%s-%03d", prefix, value);
    }
}
