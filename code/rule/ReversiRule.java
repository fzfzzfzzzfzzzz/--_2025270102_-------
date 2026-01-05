package code.rule;

import code.board.Board;
import code.game.Player;
import code.chess.Stone;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ReversiRule implements Rule {

    private static final int[][] DIRECTIONS = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1},
            {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    public static class Score {
        public final int black;
        public final int white;

        public Score(int black, int white) {
            this.black = black;
            this.white = white;
        }

        public String winner() {
            if (black > white) return "Black wins.";
            if (white > black) return "White wins.";
            return "It's a tie.";
        }

        @Override
        public String toString() {
            return "Black: " + black + " White: " + white + ". " + winner();
        }
    }

    @Override
    public boolean isValidMove(int x, int y, Player player, Board board) {
        if (!board.isInside(x, y) || !board.getCell(x, y).isEmpty()) {
            return false;
        }
        return !collectFlippable(x, y, (Stone) player.getChess(), board).isEmpty();
    }

    /**
     * 落子并翻转棋子，返回翻转的棋子数（含新落子）。0 表示非法。
     */
    public int applyMove(int x, int y, Player player, Board board) {
        List<int[]> toFlip = collectFlippable(x, y, (Stone) player.getChess(), board);
        if (toFlip.isEmpty()) {
            return 0;
        }

        board.placeChess(x, y, player.getChess());
        for (int[] pos : toFlip) {
            board.getCell(pos[0], pos[1]).setChess(player.getChess());
        }
        return toFlip.size() + 1;
    }

    public boolean hasAnyValidMove(Player player, Board board) {
        for (int x = 0; x < board.getSize(); x++) {
            for (int y = 0; y < board.getSize(); y++) {
                if (isValidMove(x, y, player, board)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isBoardFull(Board board) {
        return board.isFull();
    }

    public Score computeScore(Board board) {
        int black = 0, white = 0;
        for (int x = 0; x < board.getSize(); x++) {
            for (int y = 0; y < board.getSize(); y++) {
                Stone stone = (Stone) board.getCell(x, y).getChess();
                if (stone == Stone.BLACK) black++;
                else if (stone == Stone.WHITE) white++;
            }
        }
        return new Score(black, white);
    }

    @Override
    public boolean checkWin(Player player, Board board) {
        // 终局由 ReversiGame 判定，这里始终返回 false
        return false;
    }

    
    private List<int[]> collectFlippable(int x, int y, Stone self, Board board) {
        if (!board.isInside(x, y) || !board.getCell(x, y).isEmpty()) {
            return Collections.emptyList();
        }

        List<int[]> result = new ArrayList<>();
        for (int[] dir : DIRECTIONS) {
            int dx = dir[0], dy = dir[1];
            int cx = x + dx;
            int cy = y + dy;
            List<int[]> buffer = new ArrayList<>();

            while (board.isInside(cx, cy)) {
                Stone current = (Stone) board.getCell(cx, cy).getChess();
                if (current == Stone.EMPTY) {
                    buffer.clear();
                    break;
                }
                if (current == self) {
                    result.addAll(buffer);
                    break;
                }
                buffer.add(new int[] { cx, cy });
                cx += dx;
                cy += dy;
            }
        }
        return result;
    }
}
