import javax.swing.*;
import java.awt.*;

public class BattleshipFrame extends JFrame {
    private final JButton[][] buttons;
    private final JLabel missLabel;
    private final JLabel strikeLabel;
    private final JLabel totalMissLabel;
    private final JLabel totalHitLabel;

    private BattleshipGame game;

    public BattleshipFrame() {
        game = new BattleshipGame();
        buttons = new JButton[Board.SIZE][Board.SIZE];

        setTitle("Battleship");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Battleship", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        add(titleLabel, BorderLayout.NORTH);

        JPanel boardPanel = new JPanel(new GridLayout(Board.SIZE, Board.SIZE));
        Font cellFont = new Font("Arial", Font.BOLD, 18);

        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                JButton button = new JButton("~");
                button.setFont(cellFont);
                button.setBackground(new Color(173, 216, 230));
                final int r = row;
                final int c = col;

                button.addActionListener(e -> handleBoardClick(r, c));

                buttons[row][col] = button;
                boardPanel.add(button);
            }
        }

        add(boardPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());

        JPanel statsPanel = new JPanel(new GridLayout(2, 2));
        missLabel = new JLabel("MISS Counter: 0");
        strikeLabel = new JLabel("STRIKE Counter: 0");
        totalMissLabel = new JLabel("TOTAL MISS Counter: 0");
        totalHitLabel = new JLabel("TOTAL HIT Counter: 0");

        statsPanel.add(missLabel);
        statsPanel.add(strikeLabel);
        statsPanel.add(totalMissLabel);
        statsPanel.add(totalHitLabel);

        bottomPanel.add(statsPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton playAgainButton = new JButton("Play Again");
        JButton quitButton = new JButton("Quit");

        playAgainButton.addActionListener(e -> playAgain());
        quitButton.addActionListener(e -> quitGame());

        buttonPanel.add(playAgainButton);
        buttonPanel.add(quitButton);

        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(bottomPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void handleBoardClick(int row, int col) {
        ShotResult result = game.fireAt(row, col);
        Cell cell = game.getBoard().getCell(row, col);
        JButton button = buttons[row][col];

        if (cell.isClicked()) {
            button.setEnabled(false);

            if (cell.getState() == CellState.HIT) {
                button.setText("X");
                button.setForeground(Color.RED);
            } else if (cell.getState() == CellState.MISS) {
                button.setText("M");
                button.setForeground(Color.ORANGE);
            }
        }

        updateStats();

        if (result.sunk && !result.win) {
            JOptionPane.showMessageDialog(this, "Ship sunk!");
        }

        if (result.win) {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "You won! Play again?",
                    "Victory",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                resetGame();
            }
        }

        if (result.loss) {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "You lost! Play again?",
                    "Game Over",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                resetGame();
            }
        }
    }

    private void updateStats() {
        GameStats stats = game.getStats();
        missLabel.setText("MISS Counter: " + stats.getMissCounter());
        strikeLabel.setText("STRIKE Counter: " + stats.getStrikeCounter());
        totalMissLabel.setText("TOTAL MISS Counter: " + stats.getTotalMissCounter());
        totalHitLabel.setText("TOTAL HIT Counter: " + stats.getTotalHitCounter());
    }

    private void resetGame() {
        game.startNewGame();

        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                buttons[row][col].setText("~");
                buttons[row][col].setForeground(Color.BLACK);
                buttons[row][col].setBackground(new Color(173, 216, 230));
                buttons[row][col].setEnabled(true);
            }
        }

        updateStats();
    }

    private void playAgain() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to start a new game?",
                "Play Again",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            resetGame();
        }
    }

    private void quitGame() {
        int choice = JOptionPane.showConfirmDialog(
                this,
                "Do you want to quit the game?",
                "Quit",
                JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }
}