package hotel;

import javax.swing.SwingUtilities;
import hotel.ui.LoginFrame;

public class Main {
    public static void main(String[] args) {
        // Launch Login GUI on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new LoginFrame();
        });
    }
}
                                            