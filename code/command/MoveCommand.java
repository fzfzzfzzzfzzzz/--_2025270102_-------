package code.command;
import code.game.Game;
import code.game.Player;
import code.game.GameHistory;

/** 落子命令：执行前保存快照，失败则回滚。 */
public class MoveCommand implements Command {
    private final Game game;
    private final Player player;
    private final int x, y;
    private final GameHistory history;
    private boolean success;
    private boolean win;

    public MoveCommand(Game game, Player player, int x, int y, GameHistory history) {
        this.game = game;
        this.player = player;
        this.x = x; this.y = y;
        this.history = history;
    }

    @Override
    public void execute() {
        if (!game.makeMove(player, x, y)) {
            success = false;
            return;
        }
        history.push(game);
        success = true;
        win = game.checkWin(player);
    }

    public boolean isSuccess() { return success; }
    public boolean isWin() { return win; }
}