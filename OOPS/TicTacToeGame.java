import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeGame {

    private JFrame frame;
    private JPanel mainPanel;
    private JPanel boardPanel;
    private JLabel statusLabel;
    private JButton resetButton;
    private JButton[][] buttons;

    // Game state variables
    private String currentPlayer = "X";
    private boolean gameActive = true;
    private int movesMade = 0;

    /**
     * Constructor for the TicTacToeGame.
     * Initializes the GUI and sets up the game board.
     */
    public TicTacToeGame() {
        // Initialize the main frame
        frame = new JFrame("Tic-Tac-Toe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);

        // Main panel with a border layout
        mainPanel = new JPanel(new BorderLayout());

        // Status label at the top
        statusLabel = new JLabel("Player X's turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(statusLabel, BorderLayout.NORTH);

        // Board panel with a 3x3 grid
        boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttons = new JButton[3][3];

        // Create and add buttons to the board panel
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(new Font("Arial", Font.BOLD, 50));
                buttons[i][j].setFocusPainted(false);
                buttons[i][j].addActionListener(new ButtonClickListener());
                boardPanel.add(buttons[i][j]);
            }
        }
        mainPanel.add(boardPanel, BorderLayout.CENTER);

        // Reset button at the bottom
        resetButton = new JButton("Reset Game");
        resetButton.setFont(new Font("Arial", Font.BOLD, 16));
        resetButton.addActionListener(e -> resetGame());
        mainPanel.add(resetButton, BorderLayout.SOUTH);

        frame.add(mainPanel);
        frame.setVisible(true);
    }

    /**
     * ActionListener for the game board buttons.
     * This nested class demonstrates encapsulation.
     */
    private class ButtonClickListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            JButton buttonClicked = (JButton) e.getSource();

            // Check if the game is active and the cell is empty
            if (gameActive && buttonClicked.getText().equals("")) {
                buttonClicked.setText(currentPlayer);
                movesMade++;

                // Check for a winner or a draw
                if (checkWin()) {
                    statusLabel.setText("Player " + currentPlayer + " wins!");
                    gameActive = false;
                } else if (movesMade == 9) {
                    statusLabel.setText("It's a draw!");
                    gameActive = false;
                } else {
                    // Switch to the next player
                    switchPlayer();
                }
            }
        }
    }

    /**
     * Checks all possible winning combinations.
     * A good example of logical encapsulation.
     * @return true if there is a winner, false otherwise.
     */
    private boolean checkWin() {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (buttons[i][0].getText().equals(currentPlayer) &&
                buttons[i][1].getText().equals(currentPlayer) &&
                buttons[i][2].getText().equals(currentPlayer)) {
                highlightWinner(buttons[i][0], buttons[i][1], buttons[i][2]);
                return true;
            }
        }

        // Check columns
        for (int i = 0; i < 3; i++) {
            if (buttons[0][i].getText().equals(currentPlayer) &&
                buttons[1][i].getText().equals(currentPlayer) &&
                buttons[2][i].getText().equals(currentPlayer)) {
                highlightWinner(buttons[0][i], buttons[1][i], buttons[2][i]);
                return true;
            }
        }

        // Check diagonals
        if (buttons[0][0].getText().equals(currentPlayer) &&
            buttons[1][1].getText().equals(currentPlayer) &&
            buttons[2][2].getText().equals(currentPlayer)) {
            highlightWinner(buttons[0][0], buttons[1][1], buttons[2][2]);
            return true;
        }
        
        if (buttons[0][2].getText().equals(currentPlayer) &&
            buttons[1][1].getText().equals(currentPlayer) &&
            buttons[2][0].getText().equals(currentPlayer)) {
            highlightWinner(buttons[0][2], buttons[1][1], buttons[2][0]);
            return true;
        }

        return false;
    }

    /**
     * Highlights the winning buttons and changes their color.
     * @param b1 The first button in the winning combination.
     * @param b2 The second button in the winning combination.
     * @param b3 The third button in the winning combination.
     */
    private void highlightWinner(JButton b1, JButton b2, JButton b3) {
        b1.setBackground(Color.GREEN);
        b2.setBackground(Color.GREEN);
        b3.setBackground(Color.GREEN);
    }

    /**
     * Switches the current player between "X" and "O".
     */
    private void switchPlayer() {
        if (currentPlayer.equals("X")) {
            currentPlayer = "O";
            statusLabel.setText("Player O's turn");
        } else {
            currentPlayer = "X";
            statusLabel.setText("Player X's turn");
        }
    }

    /**
     * Resets the game to its initial state.
     */
    private void resetGame() {
        currentPlayer = "X";
        gameActive = true;
        movesMade = 0;
        statusLabel.setText("Player X's turn");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
                buttons[i][j].setBackground(null); // Reset background color
            }
        }
    }

    /**
     * Main method to start the Tic-Tac-Toe game.
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        // Use invokeLater to ensure the GUI is created on the Event Dispatch Thread
        SwingUtilities.invokeLater(TicTacToeGame::new);
    }
}
