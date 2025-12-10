package code.consoleCommand;
import code.game.GameContext;

public class RestartConsoleCommand implements ConsoleCommand {
    @Override public String name() { return "restart"; }
    @Override public String help() { return "restart - 重新开始当前游戏"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        System.out.println("Restart current game with same size.");
        ctx.restartGame();
    }
}
