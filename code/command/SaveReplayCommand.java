package code.command;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import code.game.GameReplay;
import code.game.GameContext;

/** 保存带账号信息的录像 */
public class SaveReplayCommand implements Command {
    private final GameContext ctx;
    private final String path;
    private boolean success;

    public SaveReplayCommand(GameContext ctx, String path) {
        this.ctx = ctx;
        this.path = path;
    }

    @Override
    public void execute() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            code.game.GameMomento m = ctx.getGame().createMomento();
            String[] usernames = new String[] {
                    ctx.getAccounts()[0] != null ? ctx.getAccounts()[0].getUsername() : null,
                    ctx.getAccounts()[1] != null ? ctx.getAccounts()[1].getUsername() : null
            };
            GameReplay replay = new GameReplay(m, usernames);
            oos.writeObject(replay);
            success = true;
        } catch (Exception e) {
            success = false;
            System.out.println("Save replay failed: " + e.getMessage());
        }
    }

    public boolean isSuccess() { return success; }
}
