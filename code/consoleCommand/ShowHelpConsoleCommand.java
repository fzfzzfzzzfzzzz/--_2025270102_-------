package code.consoleCommand;
import code.game.GameContext;

public class ShowHelpConsoleCommand implements ConsoleCommand {
    @Override public String name() { return "show"; }
    @Override public String help() { return "show - 显示帮助提示"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        ctx.getScreen().showHelp();
        ctx.getScreen().render();
    }
}