import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AccessoryTest {

    @Test
    public void testAccessoryImplementsProduct() {
        Accessory accessory = new Accessory("Mouse", 25.0);
        assertTrue(accessory instanceof Product, "Accessory should implement Product");
    }

    @Test
    public void testAccessoryGetters() {
        Accessory accessory = new Accessory("Keyboard", 45.0);
        assertEquals("Keyboard", accessory.getName());
        assertEquals(45.0, accessory.getPrice());
    }
}
