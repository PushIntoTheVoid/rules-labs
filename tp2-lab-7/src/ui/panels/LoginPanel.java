package ui.panels;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import ui.components.Button;
import ui.components.TextField;

public class LoginPanel extends JPanel {
    private TextField userField;
    private TextField passField;
    private Button loginButton;

    public LoginPanel() {
        this.setLayout(null);

        JLabel title = new JLabel("Inicio de Sesión");
        title.setBounds(100, 20, 200, 30);
        this.add(title);

        JLabel userLabel = new JLabel("Usuario:");
        userLabel.setBounds(50, 70, 80, 30);
        this.add(userLabel);

        userField = new TextField();
        userField.setBounds(150, 70, 180, 20);
        this.add(userField);

        JLabel passLabel = new JLabel("Contraseña:");
        passLabel.setBounds(50, 120, 100, 20);
        this.add(passLabel);

        passField = new TextField();
        passField.setBounds(150, 120, 180, 30);
        this.add(passField);

        loginButton = new Button("Iniciar Sesión");
        loginButton.setBounds(130, 180, 150, 35);
        this.add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String user = userField.getText();
                String pass = passField.getText();

                if (user.isEmpty() || pass.isEmpty()) {
                    JOptionPane.showMessageDialog(LoginPanel.this, "Todos los campos son obligatorios.");
                } else {
                    JOptionPane.showMessageDialog(LoginPanel.this, "Bienvenido, " + user + "!");
                }
            }
        });
    }
}
