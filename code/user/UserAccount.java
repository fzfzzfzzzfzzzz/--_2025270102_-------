package code.user;
import java.io.Serializable;

public class UserAccount implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    private String password; // 简化处理：明文存储。真实项目请使用哈希。
    private int matches;
    private int wins;

    public UserAccount(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getMatches() { return matches; }
    public int getWins() { return wins; }

    public void setPassword(String password) { this.password = password; }

    public void recordMatch(boolean isWin) {
        matches++;
        if (isWin) wins++;
    }
}
