package code.game;

import code.board.Board;
import code.chess.Stone;


public class GameFactory {

    public static Game createGame(int type, int boardSize) {
        switch (type) {
            case 1:
                return createGomoku(boardSize);
            case 2:
                return createGo(boardSize);
            case 3:
                return createReversi(boardSize);
            default:
                throw new IllegalArgumentException("未知游戏类型: " + type);
        }
    }

    private static Game createGomoku(int boardSize) {
        Board board = new Board(boardSize);
        Player[] players = createDefaultPlayers();
        return new GomokuGame(board, players);
    }

    private static Game createGo(int boardSize) {
        Board board = new Board(boardSize);
        Player[] players = createDefaultPlayers();
        return new GoGame(board, players);
    }

    private static Game createReversi(int boardSize) {
        Board board = new Board(boardSize);
        Player[] players = createDefaultPlayers();
        return new ReversiGame(board, players);
    }

    private static Player[] createDefaultPlayers() {
        return new Player[] {
            new Player("Black", Stone.BLACK),
            new Player("White", Stone.WHITE)
        };
    }

    public static Player[] createPlayers(String name1, String name2) {
        return new Player[] {
            new Player(name1, Stone.BLACK),
            new Player(name2, Stone.WHITE)
        };
    }


}
