import java.util.ArrayList;
import java.util.List;

public class Ship {
    private final int size;
    private int hits;
    private final List<Cell> occupiedCells;

    public Ship(int size) {
        this.size = size;
        this.hits = 0;
        this.occupiedCells = new ArrayList<>();
    }

    public int getSize() {
        return size;
    }

    public void addCell(Cell cell) {
        occupiedCells.add(cell);
        cell.setShip(this);
    }

    public void registerHit() {
        hits++;
    }

    public boolean isSunk() {
        return hits >= size;
    }

    public List<Cell> getOccupiedCells() {
        return occupiedCells;
    }
}