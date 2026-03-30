public class BattleshipGame {
    private Board board;
    private GameStats stats;
    private boolean gameOver;

    public BattleshipGame() {
        startNewGame();
    }

    public void startNewGame() {
        board = new Board();
        stats = new GameStats();
        gameOver = false;
    }

    public ShotResult fireAt(int row, int col) {
        ShotResult result = new ShotResult();

        if (gameOver) {
            result.message = "The game is already over.";
            return result;
        }

        Cell cell = board.getCell(row, col);

        if (cell.isClicked()) {
            result.message = "That cell was already clicked.";
            return result;
        }

        cell.setClicked(true);

        if (cell.hasShip()) {
            cell.setState(CellState.HIT);
            cell.getShip().registerHit();
            stats.recordHit();
            result.hit = true;
            result.message = "Hit!";

            if (cell.getShip().isSunk()) {
                result.sunk = true;
                result.message = "You sunk a ship!";
            }

            if (board.allShipsSunk()) {
                result.win = true;
                gameOver = true;
                result.message = "You won! All ships were sunk.";
            }
        } else {
            cell.setState(CellState.MISS);
            stats.recordMiss();
            result.hit = false;
            result.message = "Miss!";

            if (stats.getStrikeCounter() >= 3) {
                result.loss = true;
                gameOver = true;
                result.message = "You lost! 3 strikes reached.";
            }
        }

        return result;
    }

    public Board getBoard() {
        return board;
    }

    public GameStats getStats() {
        return stats;
    }

    public boolean isGameOver() {
        return gameOver;
    }
}