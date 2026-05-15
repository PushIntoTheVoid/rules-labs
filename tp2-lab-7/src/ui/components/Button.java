package ui.components;

import java.awt.Color;
import java.awt.Font;

import javax.swing.JButton;

import ui.config.ColorConfig;

public class Button extends JButton {
    public Button(String text) {
        super(text);
        this.setBackground(ColorConfig.secondary);
        this.setForeground(Color.WHITE);
        this.setFocusPainted(false);
        this.setFont(new Font("Arial", Font.BOLD, 14));
    }
}
