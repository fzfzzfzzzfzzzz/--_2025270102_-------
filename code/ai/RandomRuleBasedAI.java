package code.ai;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import code.board.Board;
import code.game.Game;
import code.game.Player;
import code.rule.Rule;

/** 通用随机合法位置 AI（一级） */
public class RandomRuleBasedAI implements AIStrategy {
    private final Random rnd = new Random();

    @Override
    public int[] chooseMove(Game game) {
        Board board = game.getBoard();
        Player player = game.getCurrentPlayer();
        Rule rule = game.getRule();
        List<int[]> legal = new ArrayList<>();
        int size = board.getSize();
        for (int x = 0; x < size; x++) {
            for (int y = 0; y < size; y++) {
                if (rule.isValidMove(x, y, player, board)) {
                    legal.add(new int[] { x, y });
                }
            }
        }
        if (legal.isEmpty()) return null;
        return legal.get(rnd.nextInt(legal.size()));
    }
}
