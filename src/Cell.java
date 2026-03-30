public class Cell {
    private final int row;
    private final int col;
    private boolean clicked;
    private CellState state;
    private Ship ship;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.clicked = false;
        this.state = CellState.BLANK;
        this.ship = null;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isClicked() {
        return clicked;
    }

    public void setClicked(boolean clicked) {
        this.clicked = clicked;
    }

    public CellState getState() {
        return state;
    }

    public void setState(CellState state) {
        this.state = state;
    }

    public boolean hasShip() {
        return ship != null;
    }

    public Ship getShip() {
        return ship;
    }

    public void setShip(Ship ship) {
        this.ship = ship;
    }
}