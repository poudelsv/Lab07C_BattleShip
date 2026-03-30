import java.util.ArrayList;
import java.util.List;

public class Board {
    public static final int SIZE = 10;

    private final Cell[][] cells;
    private final List<Ship> ships;

    public Board() {
        cells = new Cell[SIZE][SIZE];
        ships = new ArrayList<>();
        initialize();
    }

    public void initialize() {
        ships.clear();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                cells[row][col] = new Cell(row, col);
            }
        }
        ShipPlacementService.placeShips(this);
    }

    public Cell getCell(int row, int col) {
        return cells[row][col];
    }

    public List<Ship> getShips() {
        return ships;
    }

    public void addShip(Ship ship) {
        ships.add(ship);
    }

    public boolean allShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;
    }
}