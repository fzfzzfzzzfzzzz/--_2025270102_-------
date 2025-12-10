package code.game;
import java.io.Serializable;
import code.chess.Stone;


public class GameMomento implements Serializable {
    private final Stone[][] boardSnapshot;
    private final int currentPlayerIndex;
    private final int turns;

    public GameMomento(Stone[][] boardSnapshot, int currentPlayerIndex, int turns) {
        this.boardSnapshot = boardSnapshot;
        this.currentPlayerIndex = currentPlayerIndex;
        this.turns = turns;
    }

    public Stone[][] getBoardSnapshot() { return boardSnapshot; }
    public int getCurrentPlayerIndex() { return currentPlayerIndex; }
    public int getTurns() { return turns; }
}