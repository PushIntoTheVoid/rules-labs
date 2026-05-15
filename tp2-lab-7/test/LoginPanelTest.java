import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import ui.panels.LoginPanel;
import ui.components.Button;
import javax.swing.*;
import java.awt.*;

public class LoginPanelTest {

    @Test
    public void testLayout() {
        LoginPanel panel = new LoginPanel();
        assertNull(panel.getLayout(), "LoginPanel should use null layout");
    }

    @Test
    public void testComponentsPresence() {
        LoginPanel panel = new LoginPanel();
        Component[] components = panel.getComponents();
        
        boolean foundTitle = false;
        boolean foundUserLabel = false;
        boolean foundPassLabel = false;
        boolean foundUserField = false;
        boolean foundPassField = false;
        boolean foundButton = false;

        for (Component c : components) {
            if (c instanceof JLabel) {
                JLabel l = (JLabel) c;
                if (l.getText().equals("Inicio de Sesión")) foundTitle = true;
                if (l.getText().equals("Usuario:")) foundUserLabel = true;
                if (l.getText().equals("Contraseña:")) foundPassLabel = true;
            }
            if (c instanceof ui.components.TextField) {
                foundUserField = true;
            }
            if (c instanceof Button) {
                foundButton = true;
            }
        }

        assertTrue(foundTitle, "Title label not found");
        assertTrue(foundUserLabel, "User label not found");
        assertTrue(foundPassLabel, "Password label not found");
        // We expect at least two TextFields
        int textFieldCount = 0;
        for(Component c : components) if (c instanceof ui.components.TextField) textFieldCount++;
        assertTrue(textFieldCount >= 2, "Should have at least 2 custom text fields (ui.components.TextField)");
        assertTrue(foundButton, "Login button not found");
    }

    @Test
    public void testButtonBounds() {
        LoginPanel panel = new LoginPanel();
        Component[] components = panel.getComponents();
        Button loginBtn = null;
        for (Component c : components) {
            if (c instanceof Button) {
                loginBtn = (Button) c;
                break;
            }
        }
        assertNotNull(loginBtn, "Button should exist");
        assertEquals(new Rectangle(130, 180, 150, 35), loginBtn.getBounds(), "Button bounds should be (130, 180, 150, 35)");
    }
}
