package code.command;

import code.game.GoGame;
import code.rule.GoRule;
import code.board.Board;

/** 围棋虚着(pass)命令。 */
public class PassCommand implements Command {
    private final GoGame game;
    private boolean ended;

    public PassCommand(GoGame game) {
        this.game = game;
    }

    @Override
    public void execute() {
        GoRule rule = game.getRule();
        Board board = game.getBoard();
        rule.pass(board);
        ended = rule.isGameOver();
    }

    public boolean isEnded() { return ended; }
}
