package code.consoleCommand;

import code.command.SaveCommand;
import code.game.GameContext;

public class SaveConsoleCommand implements ConsoleCommand {
    @Override
    public String name() { return "save"; }

    @Override
    public String help() { return "save <path> - 保存当前局面到文件"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        if (args.length != 1) {
            System.out.println("Usage: save <path>");
            return;
        }
        String path = args[0];
        SaveCommand sc = new SaveCommand(ctx.getGame(), path);
        sc.execute();
        if (sc.isSuccess()) {
            System.out.println("Saved to " + path);
        } else {
            System.out.println("Save failed. Check path and permissions.");
        }
    }
}
