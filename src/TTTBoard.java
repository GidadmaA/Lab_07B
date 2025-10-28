import java.util.Arrays;

/**
 * TTTBoard - holds the board state and game logic.
 * 'X' and 'O' are marks; ' ' (space) is empty.
 */
public class TTTBoard {
    private char[][] grid;

    public static final int SIZE = 3;
    public static final char EMPTY = ' ';
    public static final char X = 'X';
    public static final char O = 'O';

    public TTTBoard() {
        grid = new char[SIZE][SIZE];
        reset();
    }

    // Reset the board to empty
    public void reset() {
        for (int r = 0; r < SIZE; r++) {
            Arrays.fill(grid[r], EMPTY);
        }
    }

    // Return mark at cell
    public char getCell(int row, int col) {
        checkBounds(row, col);
        return grid[row][col];
    }

    // Place a mark (X or O). Return true if placed, false if cell not empty.
    public boolean placeMark(int row, int col, char mark) {
        checkBounds(row, col);
        if (mark != X && mark != O) {
            throw new IllegalArgumentException("Mark must be X or O");
        }
        if (grid[row][col] != EMPTY) {
            return false;
        }
        grid[row][col] = mark;
        return true;
    }

    // Check if the given mark has a winning line
    public boolean checkWin(char mark) {
        // rows
        for (int r = 0; r < SIZE; r++) {
            boolean win = true;
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] != mark) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // cols
        for (int c = 0; c < SIZE; c++) {
            boolean win = true;
            for (int r = 0; r < SIZE; r++) {
                if (grid[r][c] != mark) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        // diag TL-BR
        boolean diag1 = true;
        for (int i = 0; i < SIZE; i++) {
            if (grid[i][i] != mark) {
                diag1 = false;
                break;
            }
        }
        if (diag1) return true;

        // diag TR-BL
        boolean diag2 = true;
        for (int i = 0; i < SIZE; i++) {
            if (grid[i][SIZE-1-i] != mark) {
                diag2 = false;
                break;
            }
        }
        if (diag2) return true;

        return false;
    }

    public boolean isFull() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (grid[r][c] == EMPTY) return false;
            }
        }
        return true;
    }

    private void checkBounds(int row, int col) {
        if (row < 0 || row >= SIZE || col < 0 || col >= SIZE) {
            throw new IndexOutOfBoundsException("Row or column out of range");
        }
    }
}