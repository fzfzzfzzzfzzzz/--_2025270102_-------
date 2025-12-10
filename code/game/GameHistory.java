package code.game;
import java.util.Stack;


public class GameHistory {

    private final Stack<GameMomento> history = new Stack<>();

    public void push(Game game) {
        history.push(game.createMomento());
    }

    public boolean undo(Game game) {
        if (history.isEmpty()) {
            return false;
        }
        GameMomento m = history.pop();
        game.restore(m);
        return true;
    }

    public void clear() {
        history.clear();
    }
}
