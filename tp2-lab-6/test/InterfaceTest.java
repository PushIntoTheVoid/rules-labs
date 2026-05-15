import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class InterfaceTest {

    @Test
    public void testProductIsInterface() {
        assertTrue(Product.class.isInterface(), "Product should be an interface");
    }

    @Test
    public void testProductHasMethods() throws NoSuchMethodException {
        Method getName = Product.class.getMethod("getName");
        Method getPrice = Product.class.getMethod("getPrice");

        assertEquals(String.class, getName.getReturnType(), "getName should return String");
        assertEquals(Double.class, getPrice.getReturnType(), "getPrice should return Double");
    }

    @Test
    public void testDiscountableIsFunctionalInterface() {
        assertTrue(Discountable.class.isInterface(), "Discountable should be an interface");
        assertNotNull(Discountable.class.getAnnotation(FunctionalInterface.class), "Discountable should be marked as @FunctionalInterface");
    }

    @Test
    public void testDiscountableHasMethod() throws NoSuchMethodException {
        Method applyDiscount = Discountable.class.getMethod("applyDiscount", Product.class);
        assertEquals(Double.class, applyDiscount.getReturnType(), "applyDiscount should return Double");
    }
}
