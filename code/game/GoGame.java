package code.game;

import code.board.Board;
import code.rule.GoRule;
import code.rule.GoRule.GoException;
import code.rule.GoRule.Score;

import java.util.Scanner;

public class GoGame extends Game {

    private String name = "Go";
    private final GoRule rule;
    private final Scanner scanner;

    public GoGame(Board board, Player[] players) {
        super(board, players);
        this.rule = new GoRule(board);
        this.scanner = new Scanner(System.in);
    }

    public GoRule getRule() {
        return rule;
    }

    /**
     * 这里不再像 Gomoku 那样自己 placeChess，
     * 而是直接调用 rule.playMove，让规则类处理提子、自杀、超级劫。
     *
     * @param x 输入坐标（建议：用户输入 1-based，这里减 1 转成 0-based）
     * @param y 同上
     */
    public boolean makeMove(Player player, int x, int y) {
        // 这里假设已经把 1-based -> 0-based 转好了
        try {
            rule.playMove(x, y, player, board);
            turns++;
            return true;
        } catch (GoException e) {
            System.out.println("Invalid move by " + player.getName() +
                    " at (" + (x + 1) + ", " + (y + 1) + "): " + e.getMessage());
            return false;
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    /** Go 没有“即时胜利”，所以这里一般不用，可以直接返回 false */
    public boolean checkWin(Player player) {
        return false;
    }

    public Player switchPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.length;
        return players[currentPlayerIndex];
    }

    public void startGame() {
        System.out.println("Go game started between " +
                players[0].getName() + " and " + players[1].getName());
        System.out.println("Input format: \"x y\" (1-based), or \"pass\".");

        while (true) {

            Player currentPlayer = this.getCurrentPlayer();
            System.out.print("Please enter move for " + currentPlayer.getName()
                    + " (\"x y\" or \"pass\"): ");

            String line = scanner.nextLine().trim();
            if (line.isEmpty()) continue;

            // 处理 pass
            if (line.equalsIgnoreCase("pass")) {
                rule.pass(board);
                System.out.println(currentPlayer.getName() + " passes.");

                if (rule.isGameOver()) {
                    System.out.println("Two consecutive passes. Game over.");
                    break;
                }

                switchPlayer();
                continue;
            }

            // 处理坐标输入
            int x, y;
            try {
                String[] parts = line.split("\\s+");
                if (parts.length != 2) {
                    System.out.println("Invalid input. Please enter \"x y\" or \"pass\".");
                    continue;
                }
                x = Integer.parseInt(parts[0]);
                y = Integer.parseInt(parts[1]);
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter numbers or \"pass\".");
                continue;
            }

            // 用户一般会习惯 1-based，这里转成 0-based；如果你的 Board 是 1-based 就不要减 1
            x -= 1;
            y -= 1;

            boolean move = makeMove(currentPlayer, x, y);
            if (!move) {
                System.out.println("Invalid move. Try again.");
                continue;
            }

            // 打印棋盘
            board.printBoard();

            // Go 不在每一步判断胜负，只在终局计分
            if (rule.isGameOver()) {
                System.out.println("Two consecutive passes. Game over.");
                break;
            }

            // 切换玩家
            switchPlayer();
        }

        // 终局计分
        Score score = rule.computeScore(board);
        System.out.println(score.toString());

        scanner.close();
    }

    public String getName() {
        return name;
    }

    public Player[] getPlayers() {
        return players;
    }
}
