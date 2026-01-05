package code.game;
import code.chess.Chess;
import java.io.Serializable;

public class Player implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private Chess chess;

    public Player(String name, Chess chess) {
        this.name = name;
        this.chess = chess;
    }

    public String getName() {
        return name;
    }

    public Chess getChess() {
        return chess;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setChess(Chess chess) {
        this.chess = chess;
    }
}