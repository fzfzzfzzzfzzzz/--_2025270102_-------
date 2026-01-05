package code.game;
import code.consoleCommand.*;
import java.util.Arrays;
import java.util.Locale;

public class GameSession {

    private final GameContext ctx;
    private final CommandRegistry registry;

    private boolean exitRequested = false;

    public GameSession(GameContext ctx, CommandRegistry registry) {
        this.ctx = ctx;
        this.registry = registry;
    }

    public boolean run() {
        Game game = ctx.getGame();
        System.out.println("Game started: " +
            gameName(ctx.getGameChoice()) +
            " on " + ctx.getBoardSize() + "x" + ctx.getBoardSize());

        ctx.getScreen().render();

        while (!ctx.isGameOver()) {
            // 如果当前为 AI，则自动执行一步
            int currentIndex = (game.getCurrentPlayer() == ctx.getPlayers()[0]) ? 0 : 1;
            int aiLevel = ctx.getAiLevels()[currentIndex];
            if (aiLevel > 0) {
                autoAIMove(ctx, aiLevel);
                game = ctx.getGame();
                if (ctx.isGameOver()) break;
                else continue;
            }

            System.out.print("[" + game.getCurrentPlayer().getName() + "]> ");
            String line = ctx.getIn().nextLine().trim();
            if (line.isEmpty()) continue;

            String[] parts = line.split("\\s+");
            String cmdName = parts[0].toLowerCase(Locale.ROOT);
            String[] args = Arrays.copyOfRange(parts, 1, parts.length);

            ConsoleCommand cmd = registry.find(cmdName);
            if (cmd == null) {
                System.out.println("Unknown command. Type help for list.");
                continue;
            }

            cmd.execute(args, ctx);

            // ExitConsoleCommand 里可以调用 GameSession.this.requestExit()
            if (exitRequested) {
                ctx.setGameOver(true);
            }
        }

        return exitRequested;
    }

    private String gameName(int type) {
        switch (type) {
            case 1: return "Gomoku";
            case 2: return "Go";
            case 3: return "Reversi";
            default: return "Unknown";
        }
    }

    public void requestExit() {
        this.exitRequested = true;
    }

    private void autoAIMove(GameContext ctx, int level) {
        Game game = ctx.getGame();
        code.ai.AIStrategy strat;
        if (level == 2) {
            if (game instanceof code.game.ReversiGame) strat = new code.ai.ReversiGreedyAI();
            else if (game instanceof code.game.GomokuGame) strat = new code.ai.GomokuHeuristicAI();
            else strat = new code.ai.RandomRuleBasedAI();
        } else {
            strat = new code.ai.RandomRuleBasedAI();
        }

        int[] move = strat.chooseMove(game);
        if (move == null) {
            // 无合法步：Reversi 传递回合；Gomoku 无步基本意味着满盘
            if (game instanceof code.game.ReversiGame) {
                System.out.println(game.getCurrentPlayer().getName() + " has no valid moves and must pass.");
                game.switchPlayer();
                ctx.getScreen().render();
                return;
            }
            System.out.println("No valid moves for AI.");
            return;
        }

        // 执行一步
        code.command.MoveCommand mc = new code.command.MoveCommand(
                game,
                game.getCurrentPlayer(),
                move[0], move[1],
                ctx.getHistory()
        );
        mc.execute();
        if (!mc.isSuccess()) {
            System.out.println("AI move failed.");
            return;
        }

        ctx.getScreen().render();

        if (mc.isWin()) {
            System.out.println(game.getCurrentPlayer().getName() + " wins!");
            if (ctx.getAccountManager() != null) {
                int winnerIndex = (game.getCurrentPlayer() == ctx.getPlayers()[0]) ? 0 : 1;
                ctx.getAccountManager().recordMatch(
                        ctx.getAccounts()[0], ctx.getAccounts()[1], winnerIndex);
            }
            ctx.setGameOver(true);
            return;
        }

        // 五子棋满盘和局
        if (game instanceof code.game.GomokuGame && ctx.getBoard().isFull()) {
            System.out.println("Draw: board is full.");
            if (ctx.getAccountManager() != null) {
                ctx.getAccountManager().recordMatch(
                        ctx.getAccounts()[0], ctx.getAccounts()[1], null);
            }
            ctx.setGameOver(true);
            return;
        }

        // 切换到下一位
        game.switchPlayer();
    }
}
