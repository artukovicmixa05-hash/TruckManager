package truckmanager;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            TruckManagerGUI prozor = new TruckManagerGUI();
            prozor.setVisible(true);
        });

    }
}

