package code.board;

import code.chess.Chess;

public class Cell {
    private int x;
    private int y;
    private Chess chess;

    public Cell(int x, int y, Chess chess) {
        this.x = x;
        this.y = y;
        this.chess = chess;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public Chess getChess() {
        return chess;
    }

    public void setChess(Chess chess) {
        this.chess = chess;
    }

    public boolean isEmpty() {
        return chess.isNUll();
    }

}
