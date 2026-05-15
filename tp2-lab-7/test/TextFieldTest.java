import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import ui.components.TextField;
import javax.swing.*;
import java.awt.*;

public class TextFieldTest {

    @Test
    public void testInheritance() {
        TextField field = new TextField();
        assertTrue(field instanceof JTextField, "TextField should extend JTextField");
    }

    @Test
    public void testPreferredSize() {
        TextField field = new TextField();
        assertEquals(new Dimension(200, 30), field.getPreferredSize(), "Preferred size should be 200x30");
    }

    @Test
    public void testColors() {
        TextField field = new TextField();
        assertEquals(Color.WHITE, field.getBackground(), "Background should be White");
        assertEquals(Color.BLACK, field.getForeground(), "Foreground should be Black");
    }

    @Test
    public void testFont() {
        TextField field = new TextField();
        Font font = field.getFont();
        assertEquals("Arial", font.getName());
        assertEquals(Font.PLAIN, font.getStyle());
        assertEquals(14, font.getSize());
    }

    @Test
    public void testBorder() {
        TextField field = new TextField();
        assertNotNull(field.getBorder(), "Border should not be null");
        // LineBorder check is a bit more specific but let's at least check it exists
    }
}
