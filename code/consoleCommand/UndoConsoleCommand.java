package code.consoleCommand;
import code.game.GameContext;
import code.command.UndoCommand;

public class UndoConsoleCommand implements ConsoleCommand {
    @Override public String name() { return "undo"; }
    @Override public String help() { return "undo - 悔棋"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        UndoCommand uc = new UndoCommand(ctx.getGame(), ctx.getHistory());
        uc.execute();
        if (uc.isSuccess()) {
            System.out.println("Undo successful.");
            ctx.getScreen().render();
        } else {
            System.out.println("Nothing to undo.");
        }
    }
}
