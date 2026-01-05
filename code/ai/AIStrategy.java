package code.ai;
import code.game.Game;

public interface AIStrategy {
    int[] chooseMove(Game game);
}
