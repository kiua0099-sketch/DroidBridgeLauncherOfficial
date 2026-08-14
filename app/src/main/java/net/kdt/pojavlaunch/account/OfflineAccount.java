package net.kdt.pojavlaunch.account;

import androidx.annotation.NonNull;

import java.util.UUID;

public class OfflineAccount extends Account {
    private String passwordHash;

    public OfflineAccount(@NonNull String username) {
        // Generate deterministic UUID from username for offline mode
        super(username, generateOfflineUuid(username));
        this.passwordHash = null;
    }

    public OfflineAccount(@NonNull String username, @NonNull String passwordHash) {
        super(username, generateOfflineUuid(username));
        this.passwordHash = passwordHash;
    }

    /**
     * Generate a deterministic UUID based on the username for offline mode.
     * This ensures the same username always produces the same UUID.
     */
    @NonNull
    private static String generateOfflineUuid(@NonNull String username) {
        String namespacedUsername = "OfflinePlayer:" + username;
        return UUID.nameUUIDFromBytes(namespacedUsername.getBytes()).toString();
    }

    public void setPasswordHash(@NonNull String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public boolean hasPassword() {
        return passwordHash != null && !passwordHash.isEmpty();
    }

    @Override
    public String getAccountType() {
        return "offline";
    }

    @Override
    public boolean isValid() {
        return username != null && !username.isEmpty() && uuid != null && !uuid.isEmpty();
    }
}
