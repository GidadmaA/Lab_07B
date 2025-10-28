import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * TTTGame - the main JFrame that contains the GUI and uses TTTBoard for rules.
 * This is written like a beginner would write it so it's clear and easy to follow.
 */
public class TTTGame extends JFrame {
    private TTTBoard board;
    private TTTTileButton[][] tiles;
    private char currentPlayer;
    private JLabel statusLabel;
    private JButton resetButton;

    public TTTGame() {
        super("Tic Tac Toe - OOP Version");
        board = new TTTBoard();
        tiles = new TTTTileButton[TTTBoard.SIZE][TTTBoard.SIZE];
        currentPlayer = TTTBoard.X;
        buildGui();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null); // center
        setVisible(true);
    }

    private void buildGui() {
        setLayout(new BorderLayout());

        // Top panel for status
        statusLabel = new JLabel("Turn: " + currentPlayer);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        add(statusLabel, BorderLayout.NORTH);

        // Center panel for 3x3 grid
        JPanel gridPanel = new JPanel(new GridLayout(TTTBoard.SIZE, TTTBoard.SIZE));
        for (int r = 0; r < TTTBoard.SIZE; r++) {
            for (int c = 0; c < TTTBoard.SIZE; c++) {
                TTTTileButton btn = new TTTTileButton(r, c);
                btn.setFont(new Font("SansSerif", Font.BOLD, 40));
                btn.addActionListener(new TileListener());
                tiles[r][c] = btn;
                gridPanel.add(btn);
            }
        }
        add(gridPanel, BorderLayout.CENTER);

        // Bottom panel for reset button
        JPanel bottom = new JPanel(new FlowLayout());
        resetButton = new JButton("Reset");
        resetButton.addActionListener(e -> doReset());
        bottom.add(resetButton);
        add(bottom, BorderLayout.SOUTH);
    }

    // Called when a player clicks a tile
    private void handleTileClick(int row, int col) {
        // try to place the mark using board
        boolean placed = board.placeMark(row, col, currentPlayer);
        if (!placed) {
            // cell already taken
            JOptionPane.showMessageDialog(this, "Cell already taken. Pick another.", "Invalid move", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // update the GUI button text
        tiles[row][col].setMark(currentPlayer);

        // check for win
        if (board.checkWin(currentPlayer)) {
            statusLabel.setText("Player " + currentPlayer + " wins!");
            disableAllTiles();
            return;
        }

        // check for draw
        if (board.isFull()) {
            statusLabel.setText("Draw!");
            return;
        }

        // switch player
        currentPlayer = (currentPlayer == TTTBoard.X) ? TTTBoard.O : TTTBoard.X;
        statusLabel.setText("Turn: " + currentPlayer);
    }

    private void disableAllTiles() {
        for (int r = 0; r < TTTBoard.SIZE; r++) {
            for (int c = 0; c < TTTBoard.SIZE; c++) {
                tiles[r][c].setEnabled(false);
            }
        }
    }

    private void enableAllTiles() {
        for (int r = 0; r < TTTBoard.SIZE; r++) {
            for (int c = 0; c < TTTBoard.SIZE; c++) {
                tiles[r][c].setEnabled(true);
            }
        }
    }

    private void doReset() {
        board.reset();
        currentPlayer = TTTBoard.X;
        statusLabel.setText("Turn: " + currentPlayer);
        for (int r = 0; r < TTTBoard.SIZE; r++) {
            for (int c = 0; c < TTTBoard.SIZE; c++) {
                tiles[r][c].setMark(TTTBoard.EMPTY);
                tiles[r][c].setEnabled(true);
            }
        }
    }

    // inner class for tile click listener
    private class TileListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            TTTTileButton btn = (TTTTileButton) e.getSource();
            handleTileClick(btn.getRow(), btn.getCol());
        }
    }

    // Main method to run the GUI
    public static void main(String[] args) {
        // Use the event dispatch thread to start GUI
        SwingUtilities.invokeLater(() -> new TTTGame());
    }
}