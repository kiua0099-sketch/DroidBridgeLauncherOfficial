package net.kdt.pojavlaunch.account;

import androidx.annotation.NonNull;

public abstract class Account {
    protected String username;
    protected String uuid;
    protected long createdAt;

    public Account(@NonNull String username, @NonNull String uuid) {
        this.username = username;
        this.uuid = uuid;
        this.createdAt = System.currentTimeMillis();
    }

    @NonNull
    public String getUsername() {
        return username;
    }

    @NonNull
    public String getUuid() {
        return uuid;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public abstract String getAccountType();

    public abstract boolean isValid();
}
