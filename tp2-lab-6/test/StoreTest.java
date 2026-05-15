import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class StoreTest {

    @Test
    public void testStoreAddProduct() {
        Store store = new Store();
        Product p = new Electronic("Phone", 500.0);
        store.addProduct(p);
        
        List<Product> products = store.getProducts();
        assertEquals(1, products.size());
        assertEquals("Phone", products.get(0).getName());
    }

    @Test
    public void testStoreApplyDiscount() {
        Store store = new Store();
        store.addProduct(new Electronic("Laptop", 1000.0));
        
        // Redirect System.out to capture output
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));
        
        try {
            // 10% discount
            Discountable tenPercent = p -> p.getPrice() * 0.9;
            store.applyDiscount(tenPercent);
            
            String output = outContent.toString();
            assertTrue(output.contains("Product: Laptop"), "Output should contain product name");
            assertTrue(output.contains("Original Price: 1000.0"), "Output should contain original price");
            assertTrue(output.contains("Discounted Price: 900.0"), "Output should contain discounted price");
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void testStoreComplexDiscounts() {
        Store store = new Store();
        store.addProduct(new Accessory("Gaming Mouse", 80.0));
        store.addProduct(new Accessory("Headphones", 150.0));

        // Variable discount: 20% if price > 100, else 10%
        Discountable variableDiscount = p -> p.getPrice() > 100 ? p.getPrice() * 0.8 : p.getPrice() * 0.9;

        // Redirect System.out to capture output
        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        try {
            store.applyDiscount(variableDiscount);
            String output = outContent.toString();

            // Mouse: 80 * 0.9 = 72
            assertTrue(output.contains("Product: Gaming Mouse"), "Should contain Gaming Mouse");
            assertTrue(output.contains("Discounted Price: 72.0"), "Should apply 10% to mouse");

            // Headphones: 150 * 0.8 = 120
            assertTrue(output.contains("Product: Headphones"), "Should contain Headphones");
            assertTrue(output.contains("Discounted Price: 120.0"), "Should apply 20% to headphones");
        } finally {
            System.setOut(originalOut);
        }
    }

    @Test
    public void testStoreCombinedDiscounts() {
        Store store = new Store();
        store.addProduct(new Accessory("Cooler", 50.0));

        // Combined discount: 10% off then subtract 5 dollars fixed
        Discountable combinedDiscount = p -> (p.getPrice() * 0.9) - 5.0;

        java.io.ByteArrayOutputStream outContent = new java.io.ByteArrayOutputStream();
        java.io.PrintStream originalOut = System.out;
        System.setOut(new java.io.PrintStream(outContent));

        try {
            store.applyDiscount(combinedDiscount);
            String output = outContent.toString();

            // Cooler: (50 * 0.9) - 5 = 45 - 5 = 40
            assertTrue(output.contains("Product: Cooler"), "Should contain Cooler");
            assertTrue(output.contains("Discounted Price: 40.0"), "Should apply combined discount (40.0)");
        } finally {
            System.setOut(originalOut);
        }
    }
}
