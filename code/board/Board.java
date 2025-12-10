package code.board;
public class Board {
    private int size;
    private Cell[][] grid;

    public Board(int size) {
        this.size = size;
        this.grid = new Cell[size][size];
        
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = new Cell(i, j, code.chess.Stone.EMPTY);
            }
        }
    }

    public int getSize() {
        return size;
    }

    public boolean isInside(int x, int y) {
        return x >= 0 && x < size && y >= 0 && y < size;
    }

    public Cell getCell(int x, int y) {
        if (!isInside(x, y)) {
            throw new IndexOutOfBoundsException("Cell coordinates out of bounds");
        }
        return grid[x][y];
    }

    public boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isValidMove(int x, int y) {
        if (!isInside(x, y)) {
            return false;
        }
        return grid[x][y].isEmpty();
    }

    public void placeChess(int x, int y, code.chess.Chess chess) {
        if (!isValidMove(x, y)) {
            throw new IllegalArgumentException("Invalid move");
        }
        grid[x][y].setChess(chess);
    }

    public void printBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (grid[i][j].isEmpty()) {
                    System.out.print("+ ");
                } else {
                    System.out.print(grid[i][j].getChess().getSymbol() + " ");
                }
            }
            System.out.println();
        }
    }

    public boolean isCellEmpty(int x, int y) {
        return grid[x][y].isEmpty();
    }
}

    
