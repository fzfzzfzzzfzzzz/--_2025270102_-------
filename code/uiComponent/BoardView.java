package code.uiComponent;
import code.board.Board;
import code.chess.Stone;
import code.game.Game;

public class BoardView implements UIComponent {

    private final Game game;

    public BoardView(Game game) {
        this.game = game;
    }

    @Override
    public void render(){
        Board board = game.getBoard();
        int size = board.getSize();

        System.out.println("=== 棋盘 ===");
        board.printBoard();
    }

}