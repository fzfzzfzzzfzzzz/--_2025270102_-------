package code.command;
import java.io.FileInputStream;
import java.io.ObjectInputStream;
import code.game.Game;
import code.game.GameMomento;

/** 读取存档并恢复局面 */
public class LoadCommand implements Command {
    private final Game game;
    private final String path;
    private boolean success;

    public LoadCommand(Game game, String path) {
        this.game = game;
        this.path = path;
    }

    @Override
    public void execute() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            GameMomento m = (GameMomento) ois.readObject();
            game.restore(m);
            success = true;
        } catch (Exception e) {
            success = false;
            System.out.println("Load failed: " + e.getMessage());
        }
    }

    public boolean isSuccess() { return success; }
}