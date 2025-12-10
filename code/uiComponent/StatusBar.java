package code.uiComponent;
import code.chess.Stone;
import code.game.Game;
import code.game.Player;

public class StatusBar implements UIComponent {

    private final Game game;

    public StatusBar(Game game) {
        this.game = game;
    }

    @Override
    public void render() {
        System.out.println("=== 状态栏 ===");

        Player current = game.getCurrentPlayer();
        System.out.printf("当前轮到：%s（%s）%n",
                current.getName(),
                current.getChess() == Stone.BLACK ? "黑" : "白");
        } 
}

