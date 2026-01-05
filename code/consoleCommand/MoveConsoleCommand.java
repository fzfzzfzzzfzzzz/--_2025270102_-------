package code.consoleCommand;
import code.game.*;
import code.command.*;
import code.board.*;

public class MoveConsoleCommand implements ConsoleCommand {

    @Override
    public String name() {
        return "move";
    }

    @Override
    public String help() {
        return "move x y  - 在坐标 (x, y) 落子";
    }

    @Override
    public void execute(String[] args, GameContext ctx) {
        if (args.length != 2) {
            System.out.println("Usage: move x y");
            return;
        }

        try {
            int x = Integer.parseInt(args[0]);
            int y = Integer.parseInt(args[1]);

            Game game = ctx.getGame();
            GameHistory history = ctx.getHistory();
            Board board = ctx.getBoard();

            MoveCommand mc = new MoveCommand(
                    game,
                    game.getCurrentPlayer(),
                    x, y,
                    history
            );
            mc.execute();

            if (!mc.isSuccess()) {
                System.out.println("Invalid move.");
                return;
            }

            ctx.getScreen().render();

            if (mc.isWin()) {
                System.out.println(game.getCurrentPlayer().getName() + " wins!");
                // 更新战绩
                if (ctx.getAccountManager() != null) {
                    int winnerIndex = (game.getCurrentPlayer() == ctx.getPlayers()[0]) ? 0 : 1;
                    ctx.getAccountManager().recordMatch(
                            ctx.getAccounts()[0], ctx.getAccounts()[1], winnerIndex);
                }
                ctx.setGameOver(true);
                return;
            }

            if (game instanceof GomokuGame && board.isFull()) {
                System.out.println("Draw: board is full.");
                if (ctx.getAccountManager() != null) {
                    ctx.getAccountManager().recordMatch(
                            ctx.getAccounts()[0], ctx.getAccounts()[1], null);
                }
                ctx.setGameOver(true);
                return;
            }

            game.switchPlayer();

        } catch (NumberFormatException e) {
            System.out.println("Invalid numbers.");
        }
    }
}
