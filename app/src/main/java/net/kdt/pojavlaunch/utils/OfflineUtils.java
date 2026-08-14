package net.kdt.pojavlaunch.utils;

import androidx.annotation.NonNull;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class OfflineUtils {
    /**
     * Hash a password using SHA-256
     */
    @NonNull
    public static String hashPassword(@NonNull String password) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(password.getBytes());
        return Base64.getEncoder().encodeToString(hash);
    }

    /**
     * Verify a password against its hash
     */
    public static boolean verifyPassword(@NonNull String password, @NonNull String hash) {
        try {
            String passwordHash = hashPassword(password);
            return passwordHash.equals(hash);
        } catch (NoSuchAlgorithmException e) {
            return false;
        }
    }

    /**
     * Generate a random token for session management
     */
    @NonNull
    public static String generateSessionToken() {
        SecureRandom random = new SecureRandom();
        byte[] bytes = new byte[32];
        random.nextBytes(bytes);
        return Base64.getEncoder().encodeToString(bytes);
    }
}
