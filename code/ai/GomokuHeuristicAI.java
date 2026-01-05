package code.ai;
import code.board.Board;
import code.chess.Stone;
import code.game.Game;
import code.game.GomokuGame;
import code.game.Player;
import code.rule.GomokuRule;
import code.rule.Rule;

/** Gomoku 二级 AI：
 * 评分策略（简化版）：
 * - 自方成五（立即胜）最高分
 * - 堵对手成五（对手若立即胜，优先堵）次高分
 * - 延长自方连线长度（四/三），双活口加权
 * - 中心偏好（越靠近中心，额外加分）
 */
public class GomokuHeuristicAI implements AIStrategy {

    @Override
    public int[] chooseMove(Game game) {
        if (!(game instanceof GomokuGame)) {
            return new RandomRuleBasedAI().chooseMove(game);
        }
        Board board = game.getBoard();
        Player me = game.getCurrentPlayer();
        Player opp = game.getPlayers()[ me == game.getPlayers()[0] ? 1 : 0 ];
        Rule rule = game.getRule();
        int size = board.getSize();
        GomokuRule gr = (rule instanceof GomokuRule) ? (GomokuRule) rule : new GomokuRule();

        int bestScore = Integer.MIN_VALUE;
        int[] best = null;
        int cx = size/2, cy = size/2;

        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (!rule.isValidMove(x, y, me, board)) continue;
                int score = evaluateMove(board, gr, x, y, me, opp, cx, cy);
                if (score > bestScore) {
                    bestScore = score;
                    best = new int[] { x, y };
                }
            }
        }
        return best != null ? best : new RandomRuleBasedAI().chooseMove(game);
    }

    private int evaluateMove(Board board, GomokuRule gr, int x, int y, Player me, Player opp, int cx, int cy) {
        // 模拟我方下子
        board.getCell(x, y).setChess(me.getChess());
        boolean myWin = gr.checkWin(me, board);
        // 撤销
        board.getCell(x, y).setChess(Stone.EMPTY);
        if (myWin) return 100000; // 立即胜

        // 若我不胜，考虑是否堵对手立即胜（对手在此下是否胜）
        board.getCell(x, y).setChess(opp.getChess());
        boolean oppWinHere = gr.checkWin(opp, board);
        board.getCell(x, y).setChess(Stone.EMPTY);
        if (oppWinHere) return 80000; // 关键点用于堵五

        // 评分：延长连线 + 双活口
        int lineScore = 0;
        lineScore = Math.max(lineScore, lineScoreDir(board, x, y, (Stone) me.getChess(), 1, 0));
        lineScore = Math.max(lineScore, lineScoreDir(board, x, y, (Stone) me.getChess(), 0, 1));
        lineScore = Math.max(lineScore, lineScoreDir(board, x, y, (Stone) me.getChess(), 1, 1));
        lineScore = Math.max(lineScore, lineScoreDir(board, x, y, (Stone) me.getChess(), 1, -1));

        // 中心偏好：距中心越近分越高
        int dist = Math.abs(x - cx) + Math.abs(y - cy);
        int centerBonus = Math.max(0, (cx + cy) - dist);

        return lineScore + centerBonus;
    }

    private int lineScoreDir(Board board, int x, int y, Stone self, int dx, int dy) {
        int size = board.getSize();
        int count = 1; // 包含即将落子
        int px = x + dx, py = y + dy;
        while (inside(size, px, py) && board.getCell(px, py).getChess() == self) { count++; px+=dx; py+=dy; }
        int end1x = px, end1y = py; // 正向末尾的第一个非 self
        px = x - dx; py = y - dy;
        while (inside(size, px, py) && board.getCell(px, py).getChess() == self) { count++; px-=dx; py-=dy; }
        int end2x = px, end2y = py; // 反向末尾的第一个非 self

        // 活口：末尾下一个是否为空
        int openEnds = 0;
        if (inside(size, end1x, end1y) && board.getCell(end1x, end1y).isEmpty()) openEnds++;
        if (inside(size, end2x, end2y) && board.getCell(end2x, end2y).isEmpty()) openEnds++;

        // 基础分：连子长度乘以权重
        int base = count * 100;
        int openBonus = (openEnds == 2 ? 80 : (openEnds == 1 ? 20 : 0));
        return base + openBonus;
    }

    private boolean inside(int size, int x, int y) {
        return x >= 0 && x < size && y >= 0 && y < size;
    }
}
