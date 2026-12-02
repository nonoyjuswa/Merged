package com.mycompany.myostockmanagement.gui;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Shared navigation utility for all JMMS Hardware Swing screens.
 * Opens the selected existing frame and closes the previous screen.
 */
public final class NavigationHelper {

    private NavigationHelper() {
        // Utility class
    }

    public static void navigate(JFrame currentFrame, JFrame destinationFrame) {
        if (destinationFrame == null) {
            throw new IllegalArgumentException("Destination frame cannot be null.");
        }

        destinationFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        destinationFrame.setLocationRelativeTo(currentFrame);
        destinationFrame.setVisible(true);

        if (currentFrame != null) {
            currentFrame.dispose();
        }
    }

    /** Adds the common Dashboard and Products routes without changing the NetBeans form layout. */
    public static void wireDashboardAndProducts(JFrame currentFrame,
                                                javax.swing.JButton dashboardButton,
                                                javax.swing.JButton productsButton) {
        if (dashboardButton != null) {
            dashboardButton.addActionListener(e -> navigate(currentFrame,
                    new MainFrame(SessionContext.getFullName(), SessionContext.getRole(), SessionContext.getEmployeeId())));
        }
        if (productsButton != null) {
            productsButton.addActionListener(e -> navigate(currentFrame, new PRODUCTS()));
        }
    }

    /** Binds the existing username/date/time labels on a screen to the authenticated session. */
    public static void wireSessionAndClock(JFrame frame,
                                           javax.swing.JLabel usernameLabel,
                                           javax.swing.JLabel dateLabel,
                                           javax.swing.JLabel timeLabel) {
        if (usernameLabel != null) usernameLabel.setText(SessionContext.getFullName());
        java.time.format.DateTimeFormatter timeFormat = java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss");
        java.time.format.DateTimeFormatter dateFormat = java.time.format.DateTimeFormatter.ofPattern("EEE dd MMM yyyy", java.util.Locale.ENGLISH);
        Runnable update = () -> {
            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            if (dateLabel != null) dateLabel.setText(now.format(dateFormat));
            if (timeLabel != null) timeLabel.setText(now.format(timeFormat));
        };
        update.run();
        javax.swing.Timer timer = new javax.swing.Timer(1000, e -> update.run());
        timer.start();
        if (frame != null) {
            frame.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override public void windowClosed(java.awt.event.WindowEvent event) { timer.stop(); }
            });
        }
    }

    public static void signOut(JFrame currentFrame) {
        SessionContext.clear();
        LoginFrame loginFrame = new LoginFrame();
        loginFrame.setLocationRelativeTo(currentFrame);
        loginFrame.setVisible(true);

        if (currentFrame != null) {
            currentFrame.dispose();
        }
    }
}
