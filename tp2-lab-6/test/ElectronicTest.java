import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ElectronicTest {

    @Test
    public void testElectronicImplementsProduct() {
        Electronic electronic = new Electronic("Test", 100.0);
        assertTrue(electronic instanceof Product, "Electronic should implement Product");
    }

    @Test
    public void testElectronicGetters() {
        Electronic electronic = new Electronic("Laptop", 1200.0);
        assertEquals("Laptop", electronic.getName());
        assertEquals(1200.0, electronic.getPrice());
    }
}
