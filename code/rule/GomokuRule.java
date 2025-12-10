package code.rule;
import code.board.Board;
import code.chess.Stone;
import code.game.Player;

public class GomokuRule implements Rule{
    
    public boolean isValidMove(int x, int y, Player player, Board board) {
        if (x < 0 || x >= board.getSize() || y < 0 || y >= board.getSize()) {
            return false;
        }
        return board.getCell(x, y).isEmpty();
    }

    public boolean checkWin(Player player, Board board) {
        Stone target = (Stone) player.getChess();
        int size = board.getSize();

        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {

                if (board.getCell(x, y).getChess() == target) {

                    if (hasFiveFrom(board, x, y, 1, 0, target) ||
                        hasFiveFrom(board, x, y, 0, 1, target) ||
                        hasFiveFrom(board, x, y, 1, 1, target) ||
                        hasFiveFrom(board, x, y, 1, -1, target)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean hasFiveFrom(Board board, int startX, int startY, int dx, int dy, Stone target) {
        int size = board.getSize();
        int count = 0;
        int x = startX;
        int y = startY;

        while (x >= 0 && x < size && y >= 0 && y < size && board.getCell(x, y).getChess() == target) {
            count++;
            if (count >= 5) {
                return true;
            }
            x += dx;
            y += dy;
        }
        return false;
    }
}
