package code.rule;
import code.board.Board;
import code.game.Player;

public interface Rule {
    boolean isValidMove(int x, int y, Player player, Board board);
    boolean checkWin(Player player, Board board);
}
