/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package gr.eleftheriadis.wikiviewer;

/**
 * Main entry point for the WikiViewer GUI application.
 * <p>
 * This class initializes the database and launches the main user interface
 * for the WikiViewer application. It uses Swing's event dispatch thread
 * to ensure thread-safe GUI creation.
 * </p>
 *
 * @author panos
 * @version 1.0
 * @see WikiViewerGUI
 * @see Database
 */
import ui.WikiViewerGUI;
import dao.Database;
import javax.swing.*;

public class WikiViewer {
    /**
     * Main method to start the WikiViewer application.
     * <p>
     * Initializes the database and launches the main GUI window.
     * </p>
     *
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Database.initialize();
        SwingUtilities.invokeLater(() -> new WikiViewerGUI().setVisible(true));
    }
}
