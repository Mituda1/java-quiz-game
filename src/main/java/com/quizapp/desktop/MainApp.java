package com.quizapp.desktop;

import com.quizapp.desktop.ui.QuizMainWindow;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Standalone Desktop Application Entry Point.
 * Launches the Quiz Game in an OS window.
 */
public class MainApp {

    public static void main(String[] args) {
        // Enforce anti-aliasing and modern high-DPI scaling
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");

        // Initialize UI thread safely
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system or modern FlatLaf dark look & feel
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                System.err.println("Defaulting to standard Swing LookAndFeel: " + e.getMessage());
            }

            // Launch the Standalone Window
            QuizMainWindow window = new QuizMainWindow();
            window.setVisible(true);
        });
    }
}