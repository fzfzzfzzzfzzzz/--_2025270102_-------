package code.game;
import code.board.Board;
import code.rule.Rule;
import code.chess.Stone;

public abstract class Game {
    Rule rule;
    Board board;
    Player[] players;
    int currentPlayerIndex = 0;
    int turns = 0;
    Move[] moveHistory;

    public Game(Board board, Player[] players) {
        this.board = board;
        this.players = players;
    }

    public Player getCurrentPlayer() { return players[currentPlayerIndex]; }
    public int getTurns() { return turns; }
    public Move[] getMoveHistory() { return moveHistory; }

    // 抽象方法：子类已实现，显式声明便于 Command 调用
    public abstract boolean makeMove(Player player, int x, int y);
    public abstract boolean checkWin(Player player);
    public abstract Player switchPlayer();

    /** 创建当前局面的备忘录快照，用于悔棋/存档。 */
    public GameMomento createMomento() {
        int size = board.getSize();
        Stone[][] snap = new Stone[size][size];
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                snap[x][y] = (Stone) board.getCell(x, y).getChess();
            }
        }
        return new GameMomento(snap, currentPlayerIndex, turns, moveHistory);
    }

    /** 从备忘录恢复局面。 */
    public void restore(GameMomento m) {
        int size = board.getSize();
        Stone[][] snap = m.getBoardSnapshot();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                board.getCell(x, y).setChess(snap[x][y]);
            }
        }
        this.currentPlayerIndex = m.getCurrentPlayerIndex();
        this.turns = m.getTurns();
        this.moveHistory = m.getMoveHistory();
    }

    public Board getBoard() { return board; }

    public Rule getRule() { return rule; }

    public Player[] getPlayers() { return players; }
}
