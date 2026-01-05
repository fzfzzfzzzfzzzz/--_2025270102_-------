package code.consoleCommand;

import code.command.ResignCommand;
import code.game.Game;
import code.game.GameContext;
import code.game.Player;

public class ResignConsoleCommand implements ConsoleCommand {
    @Override
    public String name() { return "resign"; }

    @Override
    public String help() { return "resign - 当前玩家投子认负"; }

    @Override
    public void execute(String[] args, GameContext ctx) {
        Game game = ctx.getGame();
        Player current = game.getCurrentPlayer();
        ResignCommand rc = new ResignCommand(current);
        rc.execute();
        if (rc.isResigned()) {
            Player winner = (current == ctx.getPlayers()[0]) ? ctx.getPlayers()[1] : ctx.getPlayers()[0];
            System.out.println(current.getName() + " resigns. Winner: " + winner.getName());
            if (ctx.getAccountManager() != null) {
                int winnerIndex = (winner == ctx.getPlayers()[0]) ? 0 : 1;
                ctx.getAccountManager().recordMatch(
                        ctx.getAccounts()[0], ctx.getAccounts()[1], winnerIndex);
            }
            ctx.setGameOver(true);
        }
    }
}
