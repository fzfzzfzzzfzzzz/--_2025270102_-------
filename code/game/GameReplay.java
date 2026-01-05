package code.game;
import java.io.Serializable;

/** 录像文件容器：包含局面备忘录与账号用户名 */
public class GameReplay implements Serializable {
    private static final long serialVersionUID = 1L;

    private final GameMomento momento;
    private final String[] accountUsernames; // [black, white]，可能为 null

    public GameReplay(GameMomento momento, String[] accountUsernames) {
        this.momento = momento;
        this.accountUsernames = accountUsernames;
    }

    public GameMomento getMomento() { return momento; }
    public String[] getAccountUsernames() { return accountUsernames; }
}
