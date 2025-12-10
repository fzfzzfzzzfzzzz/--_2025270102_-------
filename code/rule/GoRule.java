package code.rule;

import code.board.Board;
import code.game.Player;
import code.chess.Stone; // 假设你有这个枚举：EMPTY, BLACK, WHITE

import java.util.*;

/**
 * Tromp-Taylor Go Rule 实现：
 * - 自杀合法
 * - 超级劫（检测整个棋盘是否重复）
 * - 两次连续 pass 之后游戏结束
 * - 计分：棋子数 + 只被一方“接触到”的空点区域
 */
public class GoRule implements Rule {

    /** 落子异常：占位 or 超级劫 */
    public static class GoException extends Exception {
        public enum Type { OCCUPIED, SUPERKO }

        private final Type type;
        private final int cycleLength;

        public GoException(Type type) {
            this(type, -1);
        }

        public GoException(Type type, int cycleLength) {
            super(type == Type.OCCUPIED
                    ? "Point already occupied"
                    : "Superko, cycle length = " + cycleLength);
            this.type = type;
            this.cycleLength = cycleLength;
        }

        public Type getType() {
            return type;
        }

        public int getCycleLength() {
            return cycleLength;
        }
    }

    @Override
    public boolean isValidMove(int x, int y, Player player, Board board) {
        // 仅检查在盘内且为空；自杀允许，劫由 playMove 处理
        if (x < 0 || x >= size || y < 0 || y >= size) return false;
        return board.getCell(x, y).getChess() == Stone.EMPTY;
    }

    @Override
    public boolean checkWin(Player player, Board board) {
        // Tromp-Taylor：在 goGame 终局（两次连续 pass）后用计分决定胜负
        // 这里返回 false，实际胜负由 computeScore 计算
        return false;
    }
    
    /** 计分结果 */
    public static class Score {
        public final int black;
        public final int white;

        public Score(int black, int white) {
            this.black = black;
            this.white = white;
        }

        public String winner() {
            if (black > white) return "Black wins.";
            if (black < white) return "White wins.";
            return "It's a tie.";
        }

        @Override
        public String toString() {
            return "Black: " + black + " White: " + white + ". " + winner();
        }
    }

    /** 内部用坐标点（0-based） */
    private static class Point {
        final int x, y;
        Point(int x, int y) { this.x = x; this.y = y; }
    }

    /** 空地 BFS 的结果 */
    private static class TerritoryResult {
        final int size;
        final Stone owner; // BLACK / WHITE / EMPTY(混合或无所有者)

        TerritoryResult(int size, Stone owner) {
            this.size = size;
            this.owner = owner;
        }
    }

    private final int size;
    private final List<String> history = new ArrayList<>();
    private int consecutivePasses = 0;
    private boolean gameOver = false;

    public GoRule(Board board) {
        this.size = board.getSize();
        history.add(flattenBoardFromBoard(board)); // 初始空棋局
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public int getConsecutivePasses() {
        return consecutivePasses;
    }

    /** 玩家 pass，一般由 GoGame 调用 */
    public void pass(Board board) {
        if (gameOver) return;
        consecutivePasses++;
        history.add(flattenBoardFromBoard(board));
        if (consecutivePasses >= 2) {
            gameOver = true;
        }
    }

    /**
     * 落子 + Tromp-Taylor 逻辑
     * @param x 0-based
     * @param y 0-based
     */
    public void playMove(int x, int y, Player player, Board board) throws GoException {
        if (gameOver) {
            throw new IllegalStateException("Game is already over.");
        }
        if (!onBoard(x, y)) {
            throw new IllegalArgumentException("Point out of board: " + x + "," + y);
        }
        if (board.getCell(x, y).getChess() != Stone.EMPTY) {
            throw new GoException(GoException.Type.OCCUPIED);
        }

        // 有实际下子 -> 重置 pass 计数
        consecutivePasses = 0;

        // 把当前 Board 拷贝到临时数组，在上面做模拟
        Stone[][] newBoard = copyFromBoard(board);
        Stone myChess = (Stone) player.getChess();
        newBoard[x][y] = myChess;

        // 1. 提相邻对方无气棋串
        List<Point> opponentNeighbors = new ArrayList<>();
        for (Point n : neighbours(x, y)) {
            Stone c = newBoard[n.x][n.y];
            if (c != Stone.EMPTY && c != myChess) {
                opponentNeighbors.add(n);
            }
        }

        clearDeadGroups(newBoard, opponentNeighbors);

        // 2. 再提自己这一串（允许自杀）
        clearDeadGroups(newBoard, Collections.singletonList(new Point(x, y)));

        // 3. 超级劫检测：新棋盘不能和历史任何局面相同
        String flat = flattenBoard(newBoard);
        int idx = history.indexOf(flat);
        if (idx != -1) {
            int cycleLen = history.size() - idx;
            throw new GoException(GoException.Type.SUPERKO, cycleLen);
        }

        // 4. 合法：写回 Board，并加入历史
        applyToBoard(board, newBoard);
        history.add(flat);
    }

    /** Tromp-Taylor 计分 */
    public Score computeScore(Board board) {
        Stone[][] b = copyFromBoard(board);

        int blackScore = 0;
        int whiteScore = 0;

        // 1. 数棋子
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                Stone c = b[x][y];
                if (c == Stone.BLACK) blackScore++;
                else if (c == Stone.WHITE) whiteScore++;
            }
        }

        // 2. 数只被一方“接触到”的空地
        boolean[][] visited = new boolean[size][size];

        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (b[x][y] == Stone.EMPTY && !visited[x][y]) {
                    TerritoryResult tr = bfsEmptyRegion(b, x, y, visited);
                    if (tr.owner == Stone.BLACK) {
                        blackScore += tr.size;
                    } else if (tr.owner == Stone.WHITE) {
                        whiteScore += tr.size;
                    }
                }
            }
        }

        return new Score(blackScore, whiteScore);
    }

    // ========== 内部工具函数 ==========

    private boolean onBoard(int x, int y) {
        return x >= 0 && x < size && y >= 0 && y < size;
    }

    private List<Point> neighbours(int x, int y) {
        List<Point> res = new ArrayList<>(4);
        if (onBoard(x, y - 1)) res.add(new Point(x, y - 1));
        if (onBoard(x, y + 1)) res.add(new Point(x, y + 1));
        if (onBoard(x - 1, y)) res.add(new Point(x - 1, y));
        if (onBoard(x + 1, y)) res.add(new Point(x + 1, y));
        return res;
    }

    private Stone[][] copyFromBoard(Board board) {
        Stone[][] arr = new Stone[size][size];
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                arr[x][y] = (Stone) board.getCell(x, y).getChess();
            }
        }
        return arr;
    }

    private void applyToBoard(Board board, Stone[][] arr) {
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                board.getCell(x, y).setChess(arr[x][y]); 
            }
        }
    }

    private String flattenBoard(Stone[][] b) {
        StringBuilder sb = new StringBuilder(size * size);
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                Stone c = b[x][y];
                char ch;
                if (c == Stone.BLACK) ch = 'B';
                else if (c == Stone.WHITE) ch = 'W';
                else ch = '.';
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    private String flattenBoardFromBoard(Board board) {
        Stone[][] b = copyFromBoard(board);
        return flattenBoard(b);
    }

    /** 找到从 seed 出发的一整串同色棋子 */
    private List<Point> collectString(Stone[][] b, int sx, int sy) {
        Stone color = b[sx][sy];
        if (color == Stone.EMPTY) return Collections.emptyList();

        List<Point> group = new ArrayList<>();
        boolean[][] visited = new boolean[size][size];
        Queue<Point> q = new ArrayDeque<>();

        q.add(new Point(sx, sy));
        visited[sx][sy] = true;

        while (!q.isEmpty()) {
            Point p = q.poll();
            group.add(p);
            for (Point n : neighbours(p.x, p.y)) {
                if (!visited[n.x][n.y] && b[n.x][n.y] == color) {
                    visited[n.x][n.y] = true;
                    q.add(n);
                }
            }
        }
        return group;
    }

    private boolean hasLiberties(Stone[][] b, List<Point> group) {
        for (Point p : group) {
            for (Point n : neighbours(p.x, p.y)) {
                if (b[n.x][n.y] == Stone.EMPTY) {
                    return true;
                }
            }
        }
        return false;
    }

    /** 清除 seeds 所在颜色的所有无气棋串 */
    private void clearDeadGroups(Stone[][] b, List<Point> seeds) {
        Set<String> processed = new HashSet<>();
        for (Point seed : seeds) {
            String key = seed.x + "," + seed.y;
            if (processed.contains(key)) continue;
            if (b[seed.x][seed.y] == Stone.EMPTY) continue;

            List<Point> group = collectString(b, seed.x, seed.y);
            for (Point p : group) {
                processed.add(p.x + "," + p.y);
            }
            if (!hasLiberties(b, group)) {
                for (Point p : group) {
                    b[p.x][p.y] = Stone.EMPTY;
                }
            }
        }
    }

    /** 空点区域 BFS + 邻接棋子颜色集合 */
    private TerritoryResult bfsEmptyRegion(Stone[][] b, int sx, int sy, boolean[][] visited) {
        Queue<Point> q = new ArrayDeque<>();
        q.add(new Point(sx, sy));
        visited[sx][sy] = true;

        int regionSize = 0;
        EnumSet<Stone> neighborColors = EnumSet.noneOf(Stone.class);

        while (!q.isEmpty()) {
            Point p = q.poll();
            regionSize++;

            for (Point n : neighbours(p.x, p.y)) {
                Stone c = b[n.x][n.y];
                if (c == Stone.EMPTY) {
                    if (!visited[n.x][n.y]) {
                        visited[n.x][n.y] = true;
                        q.add(n);
                    }
                } else {
                    neighborColors.add(c);
                }
            }
        }

        Stone owner;
        if (neighborColors.size() == 1) {
            owner = neighborColors.contains(Stone.BLACK) ? Stone.BLACK : Stone.WHITE;
        } else {
            owner = Stone.EMPTY;
        }

        return new TerritoryResult(regionSize, owner);
    }
}
