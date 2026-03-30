import javax.swing.SwingUtilities;

public class BattleshipLauncher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BattleshipFrame());
    }
}