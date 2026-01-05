package code.ai;
import code.board.Board;
import code.chess.Stone;
import code.game.Game;
import code.game.Player;
import code.game.ReversiGame;

/** Reversi 贪心 AI（二级）：角点优先 + 翻子数量最大 */
public class ReversiGreedyAI implements AIStrategy {
    private static final int[][] DIRS = {
        {1,0},{-1,0},{0,1},{0,-1},{1,1},{1,-1},{-1,1},{-1,-1}
    };

    @Override
    public int[] chooseMove(Game game) {
        if (!(game instanceof ReversiGame)) {
            return new code.ai.RandomRuleBasedAI().chooseMove(game);
        }
        Board board = game.getBoard();
        Player player = game.getCurrentPlayer();
        int size = board.getSize();

        int bestScore = Integer.MIN_VALUE;
        int[] best = null;
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (!board.isInside(x,y) || !board.getCell(x,y).isEmpty()) continue;
                int flips = countFlips(x,y,(Stone)player.getChess(),board);
                if (flips <= 0) continue;
                int posWeight = positionWeight(x,y,size);
                int score = flips * 10 + posWeight; // 简单评分：翻子数优先，角>边>内
                if (score > bestScore) {
                    bestScore = score;
                    best = new int[] { x, y };
                }
            }
        }
        return best;
    }

    private int positionWeight(int x, int y, int size) {
        boolean corner = (x==0||x==size-1) && (y==0||y==size-1);
        if (corner) return 1000;
        boolean edge = (x==0||x==size-1||y==0||y==size-1);
        if (edge) return 50;
        return 0;
    }

    private int countFlips(int x, int y, Stone self, Board board) {
        int count = 0;
        for (int[] d : DIRS) {
            int dx=d[0], dy=d[1];
            int cx=x+dx, cy=y+dy;
            int tmp=0;
            while (board.isInside(cx,cy)) {
                Stone s = (Stone) board.getCell(cx,cy).getChess();
                if (s == Stone.EMPTY) { tmp=0; break; }
                if (s == self) { count += tmp; break; }
                tmp++;
                cx+=dx; cy+=dy;
            }
        }
        return count;
    }
}
