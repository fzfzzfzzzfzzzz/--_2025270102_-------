package code.command;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import code.game.Game;
import code.game.GameMomento;

public class SaveCommand implements Command {
    private final Game game;
    private final String path;
    private boolean success;

    public SaveCommand(Game game, String path) {
        this.game = game;
        this.path = path;
    }

    @Override
    public void execute() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            GameMomento m = game.createMomento();
            oos.writeObject(m);
            success = true;
        } catch (Exception e) {
            success = false;
            System.out.println("Save failed: " + e.getMessage());
        }
    }

    public boolean isSuccess() { return success; }
}