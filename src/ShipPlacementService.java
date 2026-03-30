import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ShipPlacementService {
    private static final Random random = new Random();

    public static void placeShips(Board board) {
        int[] shipSizes = {5, 4, 3, 3, 2};

        for (int size : shipSizes) {
            boolean placed = false;

            while (!placed) {
                boolean horizontal = random.nextBoolean();

                if (horizontal) {
                    int row = random.nextInt(Board.SIZE);
                    List<Integer> validStarts = new ArrayList<>();

                    for (int startCol = 0; startCol <= Board.SIZE - size; startCol++) {
                        if (canPlaceHorizontally(board, row, startCol, size)) {
                            validStarts.add(startCol);
                        }
                    }

                    if (!validStarts.isEmpty()) {
                        int startCol = validStarts.get(random.nextInt(validStarts.size()));
                        Ship ship = new Ship(size);
                        for (int c = startCol; c < startCol + size; c++) {
                            Cell cell = board.getCell(row, c);
                            ship.addCell(cell);
                        }
                        board.addShip(ship);
                        placed = true;
                    }
                } else {
                    int col = random.nextInt(Board.SIZE);
                    List<Integer> validStarts = new ArrayList<>();

                    for (int startRow = 0; startRow <= Board.SIZE - size; startRow++) {
                        if (canPlaceVertically(board, startRow, col, size)) {
                            validStarts.add(startRow);
                        }
                    }

                    if (!validStarts.isEmpty()) {
                        int startRow = validStarts.get(random.nextInt(validStarts.size()));
                        Ship ship = new Ship(size);
                        for (int r = startRow; r < startRow + size; r++) {
                            Cell cell = board.getCell(r, col);
                            ship.addCell(cell);
                        }
                        board.addShip(ship);
                        placed = true;
                    }
                }
            }
        }
    }

    private static boolean canPlaceHorizontally(Board board, int row, int startCol, int size) {
        for (int c = startCol; c < startCol + size; c++) {
            if (board.getCell(row, c).hasShip()) {
                return false;
            }
        }
        return true;
    }

    private static boolean canPlaceVertically(Board board, int startRow, int col, int size) {
        for (int r = startRow; r < startRow + size; r++) {
            if (board.getCell(r, col).hasShip()) {
                return false;
            }
        }
        return true;
    }
}