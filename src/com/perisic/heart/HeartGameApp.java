package com.perisic.heart;

import com.perisic.heart.peripherals.LoginGUI;

public class HeartGameApp {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new LoginGUI().setVisible(true);
        });
    }
}