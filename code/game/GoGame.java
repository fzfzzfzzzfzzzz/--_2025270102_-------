package code.game;

import code.board.Board;
import code.rule.GoRule;
import code.rule.GoRule.GoException;
import code.rule.GoRule.Score;

import java.util.Scanner;

public class GoGame extends Game {

    private String name = "Go";
    private final GoRule rule;

    public GoGame(Board board, Player[] players) {
        super(board, players);
        this.rule = new GoRule(board);
    }

    public GoRule getRule() {
        return rule;
    }

    /**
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

    public String getName() {
        return name;
    }

    public Player[] getPlayers() {
        return players;
    }
}
