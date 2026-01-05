package code.game;
import code.board.Board;
import code.rule.GomokuRule;
import code.rule.Rule;

public class GomokuGame extends Game {

    private String name = "Gomoku";
    private final Rule rule;

    public GomokuGame(Board board, Player[] players) {
        super(board, players);
        this.rule = new GomokuRule();
        this.moveHistory = new Move[board.getSize() * board.getSize()];
    }

    public Rule getRule() {
        return rule;
    }

    public boolean makeMove(Player player, int x, int y) {
        boolean validMove = rule.isValidMove(x, y, player, board);
        if (validMove) {
            board.placeChess(x, y, player.getChess());
            turns++;
            moveHistory[turns - 1] = new Move(player, x, y);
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

    public String getName() {
        return name;
    }

    public Player[] getPlayers() {
        return players;
    }

}