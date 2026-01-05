package code.game;

import code.board.Board;
import code.chess.Stone;
import code.rule.ReversiRule;

public class ReversiGame extends Game {

    private final ReversiRule rule;
    private boolean gameOver = false;

    public ReversiGame(Board board, Player[] players) {
        super(board, players);
        this.rule = new ReversiRule();
        this.moveHistory = new Move[board.getSize() * board.getSize()];
        initBoard(board);
    }

    public ReversiRule getRule() {
        return rule;
    }

    @Override
    public boolean makeMove(Player player, int x, int y) {
        if (gameOver) {
            return false;
        }
        int flipped = rule.applyMove(x, y, player, board);
        if (flipped <= 0) {
            System.out.println("Invalid move by " + player.getName() + " at (" + x + ", " + y + ")");
            return false;
        }
        turns++;
        moveHistory[turns - 1] = new Move(player, x, y);
        evaluateEnd();
        return true;
    }

    @Override
    public boolean checkWin(Player player) {
        if (!gameOver) {
            return false;
        }
        ReversiRule.Score score = rule.computeScore(board);
        if (score.black == score.white) {
            return false;
        }
        Stone self = (Stone) player.getChess();
        return (self == Stone.BLACK && score.black > score.white) ||
               (self == Stone.WHITE && score.white > score.black);
    }

    @Override
    public Player switchPlayer() {
        int nextIndex = (currentPlayerIndex + 1) % players.length;
        Player nextPlayer = players[nextIndex];

        boolean nextHasMove = rule.hasAnyValidMove(nextPlayer, board);
        boolean currentHasMove = rule.hasAnyValidMove(players[currentPlayerIndex], board);

        if (!nextHasMove && !currentHasMove) {
            gameOver = true;
            return players[currentPlayerIndex];
        }

        if (!nextHasMove) {
            System.out.println(nextPlayer.getName() + " has no valid moves and must pass.");
            return players[currentPlayerIndex];
        }

        currentPlayerIndex = nextIndex;
        evaluateEnd();
        return players[currentPlayerIndex];
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public ReversiRule.Score getScore() {
        return rule.computeScore(board);
    }

    private void initBoard(Board board) {
        int size = board.getSize();
        int mid1 = size / 2 - 1;
        int mid2 = size / 2;
        board.getCell(mid1, mid1).setChess(Stone.WHITE);
        board.getCell(mid2, mid2).setChess(Stone.WHITE);
        board.getCell(mid1, mid2).setChess(Stone.BLACK);
        board.getCell(mid2, mid1).setChess(Stone.BLACK);
    }

    private void evaluateEnd() {
        boolean blackHas = rule.hasAnyValidMove(players[0], board);
        boolean whiteHas = rule.hasAnyValidMove(players[1], board);
        if (rule.isBoardFull(board) || (!blackHas && !whiteHas)) {
            gameOver = true;
        }
    }
}
