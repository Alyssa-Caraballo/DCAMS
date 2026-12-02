package com.dcams.main;

import com.dcams.gui.MainFrame;
import javax.swing.*;

/**
 * Entry point class to launch DCAMS Swing GUI
 * <p>
 * Schedules {@link MainFrame} creation on the GUI
 */

public class MainApplication {

    /**
     * Starts DCAMS desktop application
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        // Ensure GUI runs
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
