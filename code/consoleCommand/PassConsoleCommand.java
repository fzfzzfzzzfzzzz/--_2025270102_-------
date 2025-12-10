package code.consoleCommand;

import code.command.PassCommand;
import code.game.GameContext;
import code.game.GoGame;

public class PassConsoleCommand implements ConsoleCommand {
    @Override
    public String name() { return "pass"; }

    @Override
    public String help() { return "pass - 围棋虚着，不落子"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        if (!(ctx.getGame() instanceof GoGame)) {
            System.out.println("Pass is only for Go.");
            return;
        }
        PassCommand pc = new PassCommand((GoGame) ctx.getGame());
        pc.execute();
        if (pc.isEnded()) {
            System.out.println("Two consecutive passes. Game over.");
            ctx.setGameOver(true);
        } else {
            ctx.getGame().switchPlayer();
            ctx.getScreen().render();
        }
    }
}
