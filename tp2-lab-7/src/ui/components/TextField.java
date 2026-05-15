package ui.components;

import javax.swing.*;
import java.awt.*;

public class TextField extends JTextField {

    public TextField() {
        super();
        this.setPreferredSize(new Dimension(200, 30));
        this.setBackground(Color.WHITE);
        this.setForeground(Color.BLACK);
        this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        this.setFont(new Font("Arial", Font.PLAIN, 14));
    }
}