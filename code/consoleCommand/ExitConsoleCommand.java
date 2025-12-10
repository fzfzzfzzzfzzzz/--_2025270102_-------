package code.consoleCommand;
import code.game.GameContext;

public class ExitConsoleCommand implements ConsoleCommand {

    @Override public String name() { return "exit"; }
    @Override public String help() { return "exit - 退出当前游戏或程序"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        // 这里需要拿到 GameSession，常见做法是通过构造函数传一个回调
        System.out.println("Exiting...");
        ctx.setGameOver(true);
        // 如果你想让它退出整个程序，可以在构造时把一个 Runnable 传进来，然后这里调用
    }
}
