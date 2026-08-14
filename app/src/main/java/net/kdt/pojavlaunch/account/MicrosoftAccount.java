package net.kdt.pojavlaunch.account;

import androidx.annotation.NonNull;

public class MicrosoftAccount extends Account {
    private String accessToken;
    private String refreshToken;
    private long expiresAt;

    public MicrosoftAccount(@NonNull String username, @NonNull String uuid, 
                           @NonNull String accessToken, @NonNull String refreshToken, long expiresAt) {
        super(username, uuid);
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.expiresAt = expiresAt;
    }

    @NonNull
    public String getAccessToken() {
        return accessToken;
    }

    @NonNull
    public String getRefreshToken() {
        return refreshToken;
    }

    public long getExpiresAt() {
        return expiresAt;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > expiresAt;
    }

    @Override
    public String getAccountType() {
        return "microsoft";
    }

    @Override
    public boolean isValid() {
        return accessToken != null && !accessToken.isEmpty() && uuid != null && !uuid.isEmpty();
    }
}
