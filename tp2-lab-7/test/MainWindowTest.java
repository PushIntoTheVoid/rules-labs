import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import javax.swing.*;
import java.awt.*;
import ui.panels.LoginPanel;

public class MainWindowTest {

    @Test
    public void testFrameProperties() {
        MainWindow window = new MainWindow();
        assertEquals("Aplicación de Ejemplo", window.getTitle());
        assertEquals(new Dimension(800, 600), window.getSize());
        assertEquals(JFrame.EXIT_ON_CLOSE, window.getDefaultCloseOperation());
        assertNull(window.getContentPane().getLayout(), "MainWindow content pane should use null layout");
    }

    @Test
    public void testLoginPanelPresence() {
        MainWindow window = new MainWindow();
        Component[] components = window.getContentPane().getComponents();
        LoginPanel loginPanel = null;
        for (Component c : components) {
            if (c instanceof LoginPanel) {
                loginPanel = (LoginPanel) c;
                break;
            }
        }
        assertNotNull(loginPanel, "LoginPanel should be added to MainWindow");
        assertEquals(new Dimension(400, 300), loginPanel.getSize());
        assertEquals(new Point(400, 200), loginPanel.getLocation());
    }
}
