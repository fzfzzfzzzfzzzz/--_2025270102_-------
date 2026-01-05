package code.user;
import java.io.*;
import java.util.*;

public class AccountManager {
    private final File storeFile;
    private Map<String, UserAccount> accounts = new HashMap<>();

    public AccountManager(String path) {
        this.storeFile = new File(path);
        load();
    }

    @SuppressWarnings("unchecked")
    public void load() {
        if (!storeFile.exists()) {
            accounts = new HashMap<>();
            return;
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(storeFile))) {
            Object obj = ois.readObject();
            if (obj instanceof Map) {
                accounts = (Map<String, UserAccount>) obj;
            }
        } catch (Exception e) {
            accounts = new HashMap<>();
        }
    }

    public void save() {
        try {
            File parent = storeFile.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(storeFile))) {
            oos.writeObject(accounts);
            }
        } catch (Exception e) {
            System.out.println("Save accounts failed: " + e.getMessage());
        }
    }

    public UserAccount login(String username, String password) {
        UserAccount acc = accounts.get(username);
        if (acc != null && Objects.equals(acc.getPassword(), password)) {
            return acc;
        }
        return null;
    }

    public UserAccount register(String username, String password) {
        if (accounts.containsKey(username)) {
            return null;
        }
        UserAccount acc = new UserAccount(username, password);
        accounts.put(username, acc);
        save();
        return acc;
    }

    public UserAccount find(String username) { return accounts.get(username); }

    public void recordMatch(UserAccount black, UserAccount white, Integer winnerIndex) {
        if (black != null) black.recordMatch(winnerIndex != null && winnerIndex == 0);
        if (white != null) white.recordMatch(winnerIndex != null && winnerIndex == 1);
        save();
    }
}
