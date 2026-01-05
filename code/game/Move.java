package code.game;
import java.io.Serializable;

public class Move implements Serializable {
    private static final long serialVersionUID = 1L;
    private final Player player;
    private final int x;
    private final int y;
    
    public Move(Player player, int x, int y) {
        this.player = player;
        this.x = x;
        this.y = y;
    }

    public Player getPlayer() {
        return player;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
