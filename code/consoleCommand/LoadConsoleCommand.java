package code.consoleCommand;

import code.command.LoadCommand;
import code.game.GameContext;

public class LoadConsoleCommand implements ConsoleCommand {
    @Override
    public String name() { return "load"; }

    @Override
    public String help() { return "load <path> - 从文件读取并覆盖当前局面"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        if (args.length != 1) {
            System.out.println("Usage: load <path>");
            return;
        }
        String path = args[0];
        LoadCommand lc = new LoadCommand(ctx.getGame(), path);
        lc.execute();
        if (lc.isSuccess()) {
            System.out.println("Loaded from " + path);
            ctx.getScreen().render();
        } else {
            System.out.println("Load failed. Check file and format.");
        }
    }
}
