import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import ui.components.Button;
import ui.config.ColorConfig;
import javax.swing.*;
import java.awt.*;

public class ButtonTest {

    @Test
    public void testInheritance() {
        Button button = new Button("Test");
        assertTrue(button instanceof JButton, "Button should extend JButton");
    }

    @Test
    public void testColors() {
        Button button = new Button("Test");
        assertEquals(ColorConfig.secondary, button.getBackground(), "Background should be secondary color");
        assertEquals(Color.WHITE, button.getForeground(), "Foreground should be White");
    }

    @Test
    public void testFocusPainted() {
        Button button = new Button("Test");
        assertFalse(button.isFocusPainted(), "Focus painted should be false");
    }

    @Test
    public void testFont() {
        Button button = new Button("Test");
        Font font = button.getFont();
        assertEquals("Arial", font.getName());
        assertEquals(Font.BOLD, font.getStyle());
        assertEquals(14, font.getSize());
    }
}
