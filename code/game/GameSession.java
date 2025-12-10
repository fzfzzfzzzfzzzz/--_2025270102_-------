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
                (ctx.getGameChoice() == 1 ? "Gomoku" : "Go") +
                " on " + ctx.getBoardSize() + "x" + ctx.getBoardSize());

        ctx.getScreen().render();

        while (!ctx.isGameOver()) {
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

    public void requestExit() {
        this.exitRequested = true;
    }
}
