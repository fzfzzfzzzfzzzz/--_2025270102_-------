package code.command;
import code.game.Game;
import code.game.GameHistory;

public class UndoCommand implements Command {
    private final Game game;
    private final GameHistory history;
    private boolean success;

    public UndoCommand(Game game, GameHistory history) {
        this.game = game;
        this.history = history;
    }

    @Override
    public void execute() {
        success = history.undo(game);
    }

    public boolean isSuccess() { return success; }
}