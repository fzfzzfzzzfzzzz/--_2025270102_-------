package code.game;
import code.board.Board;
import code.rule.GomokuRule;
import code.rule.Rule;
import java.util.Scanner;

public class GomokuGame extends Game {

    private String name = "Gomoku";
    private final Rule rule;
    private final Scanner scanner;

    public GomokuGame(Board board, Player[] players) {
        super(board, players);
        this.rule = new GomokuRule();
        this.scanner = new Scanner(System.in);
    }

    public Rule getRule() {
        return rule;
    }

    public boolean makeMove(Player player, int x, int y) {
        boolean validMove = rule.isValidMove(x, y, player, board);
        if (validMove) {
            board.placeChess(x, y, player.getChess());
            turns++;
        } else {
            System.out.println("Invalid move by " + player.getName() + " at (" + x + ", " + y + ")");
        }
        return validMove;
    }

    public boolean checkWin(Player player) {
        return rule.checkWin(player, board);
    }

    public Player switchPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.length;
        return players[currentPlayerIndex];
    }

    public void startGame() {
        System.out.println("Game started between " + players[0].getName() + " and " + players[1].getName());

        // 游戏循环
        while (true) {

            Player currentPlayer = this.getCurrentPlayer();
            System.out.println("Please enter move for " + currentPlayer.getName() + " (x y): ");

            int x, y;

            try {
                x = scanner.nextInt();
                y = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter numbers.");
                scanner.nextLine(); // 清除无效输入
                continue;
            }

            // 尝试落子
            boolean move = makeMove(currentPlayer, x, y);

            if (!move) {
                System.out.println("Invalid move. Try again.");
                continue;
            }

            // 打印棋盘
            board.printBoard();

            // 检查胜负
            if (checkWin(currentPlayer)) {
                System.out.println(currentPlayer.getName() + " wins!");
                break;
            }

            // 切换玩家
            currentPlayer = switchPlayer();

        }

        scanner.close();
    }

    public String getName() {
        return name;
    }

    public Player[] getPlayers() {
        return players;
    }

}