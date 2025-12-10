package code.consoleCommand;
import code.game.GameContext;

public class HideHelpConsoleCommand implements ConsoleCommand {
    @Override public String name() { return "hide"; }
    @Override public String help() { return "hide - 隐藏帮助提示"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        ctx.getScreen().hideHelp();
        System.out.println("Hints hidden.");
        ctx.getScreen().render();
    }
}