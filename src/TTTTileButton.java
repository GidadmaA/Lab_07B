import javax.swing.JButton;

/**
 * TTTTileButton - small subclass of JButton that stores its row and column.
 */
public class TTTTileButton extends JButton {
    private final int row;
    private final int col;

    public TTTTileButton(int row, int col) {
        super(""); // empty text to start
        this.row = row;
        this.col = col;
        setFocusable(false);
    }

    public int getRow() { return row; }
    public int getCol() { return col; }

    // Convenience to set the displayed mark
    public void setMark(char mark) {
        if (mark == TTTBoard.X || mark == TTTBoard.O) {
            setText(String.valueOf(mark));
        } else {
            setText("");
        }
    }
}