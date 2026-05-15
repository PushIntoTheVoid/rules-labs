import java.awt.Dimension;

import javax.swing.JFrame;

import ui.panels.LoginPanel;

public class MainWindow extends JFrame {

    public MainWindow() {
        this.setTitle("Aplicación de Ejemplo");
        this.setSize(800, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        initUi();
    }

    private void initUi() {
        LoginPanel loginPanel = new LoginPanel();
        loginPanel.setSize(new Dimension(400, 300));
        loginPanel.setLocation(400, 200);
        this.add(loginPanel);
    }
}
