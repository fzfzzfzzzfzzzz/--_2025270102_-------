package code.consoleCommand;

import code.command.SaveReplayCommand;
import code.game.GameContext;

public class SaveReplayConsoleCommand implements ConsoleCommand {
    @Override
    public String name() { return "savereplay"; }

    @Override
    public String help() { return "saveReplay <path> - 保存录像并包含账号信息"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        if (args.length != 1) {
            System.out.println("Usage: saveReplay <path>");
            return;
        }
        String path = args[0];
        SaveReplayCommand sc = new SaveReplayCommand(ctx, path);
        sc.execute();
        if (sc.isSuccess()) {
            System.out.println("Replay saved to " + path);
        } else {
            System.out.println("Save replay failed. Check path and permissions.");
        }
    }
}
