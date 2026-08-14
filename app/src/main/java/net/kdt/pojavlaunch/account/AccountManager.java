package net.kdt.pojavlaunch.account;

import android.content.Context;
import android.content.SharedPreferences;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class AccountManager {
    private static final String PREFS_NAME = "accounts";
    private static final String KEY_ACCOUNTS = "accounts_list";
    private static final String KEY_LAST_ACCOUNT = "last_account";

    private final SharedPreferences preferences;
    private final List<Account> accounts;
    private Account currentAccount;

    public AccountManager(@NonNull Context context) {
        this.preferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        this.accounts = new ArrayList<>();
        loadAccountsFromPreferences();
    }

    /**
     * Add a new offline account
     */
    public void addOfflineAccount(@NonNull String username) {
        OfflineAccount account = new OfflineAccount(username);
        accounts.add(account);
        saveAccountsToPreferences();
    }

    /**
     * Add a new offline account with password protection
     */
    public void addOfflineAccount(@NonNull String username, @NonNull String passwordHash) {
        OfflineAccount account = new OfflineAccount(username, passwordHash);
        accounts.add(account);
        saveAccountsToPreferences();
    }

    /**
     * Add a Microsoft account
     */
    public void addMicrosoftAccount(@NonNull String username, @NonNull String uuid,
                                   @NonNull String accessToken, @NonNull String refreshToken,
                                   long expiresAt) {
        MicrosoftAccount account = new MicrosoftAccount(username, uuid, accessToken, refreshToken, expiresAt);
        accounts.add(account);
        saveAccountsToPreferences();
    }

    /**
     * Get all accounts
     */
    @NonNull
    public List<Account> getAllAccounts() {
        return new ArrayList<>(accounts);
    }

    /**
     * Get account by username
     */
    @Nullable
    public Account getAccountByUsername(@NonNull String username) {
        for (Account account : accounts) {
            if (account.getUsername().equals(username)) {
                return account;
            }
        }
        return null;
    }

    /**
     * Get account by UUID
     */
    @Nullable
    public Account getAccountByUuid(@NonNull String uuid) {
        for (Account account : accounts) {
            if (account.getUuid().equals(uuid)) {
                return account;
            }
        }
        return null;
    }

    /**
     * Remove account
     */
    public boolean removeAccount(@NonNull String username) {
        boolean removed = accounts.removeIf(account -> account.getUsername().equals(username));
        if (removed) {
            if (currentAccount != null && currentAccount.getUsername().equals(username)) {
                currentAccount = null;
            }
            saveAccountsToPreferences();
        }
        return removed;
    }

    /**
     * Set current account
     */
    public void setCurrentAccount(@NonNull Account account) {
        this.currentAccount = account;
        preferences.edit().putString(KEY_LAST_ACCOUNT, account.getUsername()).apply();
    }

    /**
     * Get current account
     */
    @Nullable
    public Account getCurrentAccount() {
        if (currentAccount == null) {
            String lastAccountName = preferences.getString(KEY_LAST_ACCOUNT, null);
            if (lastAccountName != null) {
                currentAccount = getAccountByUsername(lastAccountName);
            }
        }
        return currentAccount;
    }

    /**
     * Check if username exists
     */
    public boolean accountExists(@NonNull String username) {
        return getAccountByUsername(username) != null;
    }

    /**
     * Get offline accounts only
     */
    @NonNull
    public List<OfflineAccount> getOfflineAccounts() {
        List<OfflineAccount> offlineAccounts = new ArrayList<>();
        for (Account account : accounts) {
            if (account instanceof OfflineAccount) {
                offlineAccounts.add((OfflineAccount) account);
            }
        }
        return offlineAccounts;
    }

    /**
     * Get Microsoft accounts only
     */
    @NonNull
    public List<MicrosoftAccount> getMicrosoftAccounts() {
        List<MicrosoftAccount> microsoftAccounts = new ArrayList<>();
        for (Account account : accounts) {
            if (account instanceof MicrosoftAccount) {
                microsoftAccounts.add((MicrosoftAccount) account);
            }
        }
        return microsoftAccounts;
    }

    private void saveAccountsToPreferences() {
        // TODO: Implement serialization of accounts to SharedPreferences
        // This should securely store account data
    }

    private void loadAccountsFromPreferences() {
        // TODO: Implement deserialization of accounts from SharedPreferences
        // Load saved accounts on initialization
    }
}
