package code.uiComponent;
import code.chess.Stone;
import code.game.Game;
import code.game.Player;
import code.game.GameContext;
import code.user.UserAccount;

public class StatusBar implements UIComponent {

    private final GameContext ctx;


    public StatusBar(GameContext ctx) {
        this.ctx = ctx;
    }

    @Override
    public void render() {
        System.out.println("=== 状态栏 ===");

        Game game = ctx.getGame();
        Player current = game.getCurrentPlayer();
        System.out.printf("当前轮到：%s（%s）%n",
                current.getName(),
                current.getChess() == Stone.BLACK ? "黑" : "白");
        // 展示账号战绩
        Player[] players = ctx.getPlayers();
        UserAccount[] accounts = ctx.getAccounts();
        for (int i = 0; i < 2; i++) {
            String role = (players[i].getChess() == Stone.BLACK) ? "黑方" : "白方";
            UserAccount acc = accounts[i];
            String label;
            if (players[i].getName().equalsIgnoreCase("AI")) {
                label = "AI";
            } else if (acc == null) {
                label = "游客";
            } else {
                label = acc.getUsername() + " (对战:" + acc.getMatches() + ", 胜:" + acc.getWins() + ")";
            }
            System.out.println(role + ": " + label);
        }
        } 
}

