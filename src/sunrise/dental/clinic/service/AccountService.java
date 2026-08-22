package sunrise.dental.clinic.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Shared account workflow used by the Swing prototype.
 * Replace this in-memory repository with the database layer when persistence is added.
 */
public final class AccountService {
    public enum Status { PENDING, ACTIVE, REJECTED, DISABLED }

    public static final class Account {
        private final String id;
        private final String fullName;
        private final String username;
        private final String email;
        private final String password;
        private String role;
        private Status status;

        private Account(String id, String fullName, String username, String email,
                String password, String role, Status status) {
            this.id = id;
            this.fullName = fullName;
            this.username = username;
            this.email = email;
            this.password = password;
            this.role = role;
            this.status = status;
        }

        public String getId() { return id; }
        public String getFullName() { return fullName; }
        public String getUsername() { return username; }
        public String getEmail() { return email; }
        public String getRole() { return role; }
        public Status getStatus() { return status; }
    }

    public static final class LoginResult {
        private final Account account;
        private final String message;

        private LoginResult(Account account, String message) {
            this.account = account;
            this.message = message;
        }

        public boolean isSuccessful() { return account != null; }
        public Account getAccount() { return account; }
        public String getMessage() { return message; }
    }

    private static final AccountService INSTANCE = new AccountService();
    private final List<Account> accounts = new ArrayList<>();
    private int nextId = 2;

    private AccountService() {
        accounts.add(new Account("USR-001", "System Administrator", "admin",
                "admin@sunrisedental.local", "Admin@123", "Administrator", Status.ACTIVE));
    }

    public static AccountService getInstance() { return INSTANCE; }

    public synchronized String requestAccount(String fullName, String username, String email,
            String password, String requestedRole) {
        if (findByUsername(username) != null) {
            return "That username is already registered.";
        }
        String id = String.format("USR-%03d", nextId++);
        accounts.add(new Account(id, fullName, username, email, password, requestedRole, Status.PENDING));
        return null;
    }

    public synchronized LoginResult login(String username, String password) {
        Account account = findByUsername(username);
        if (account == null || !account.password.equals(password)) {
            return new LoginResult(null, "Invalid username or password.");
        }
        if (account.status == Status.PENDING) {
            return new LoginResult(null, "Your account is awaiting administrator approval.");
        }
        if (account.status == Status.REJECTED) {
            return new LoginResult(null, "Your account request was rejected. Contact the administrator.");
        }
        if (account.status != Status.ACTIVE) {
            return new LoginResult(null, "This account is disabled. Contact the administrator.");
        }
        return new LoginResult(account, null);
    }

    public synchronized List<Account> getPendingAccounts() {
        List<Account> result = new ArrayList<>();
        for (Account account : accounts) if (account.status == Status.PENDING) result.add(account);
        return Collections.unmodifiableList(result);
    }

    public synchronized List<Account> getAccounts() {
        return Collections.unmodifiableList(new ArrayList<>(accounts));
    }

    public synchronized void approve(String id, String approvedRole) {
        Account account = findById(id);
        if (account != null && account.status == Status.PENDING) {
            account.role = approvedRole;
            account.status = Status.ACTIVE;
        }
    }

    public synchronized void reject(String id) {
        Account account = findById(id);
        if (account != null && account.status == Status.PENDING) account.status = Status.REJECTED;
    }

    private Account findByUsername(String username) {
        for (Account account : accounts) if (account.username.equalsIgnoreCase(username)) return account;
        return null;
    }

    private Account findById(String id) {
        for (Account account : accounts) if (account.id.equals(id)) return account;
        return null;
    }
}
