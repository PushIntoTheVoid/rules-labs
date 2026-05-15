import java.util.ArrayList;
import java.util.List;

public class Store {
    private List<Product> products;

    public Store() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        this.products.add(product);
    }

    public void applyDiscount(Discountable discount) {
        for (Product product : products) {
            Double newPrice = discount.applyDiscount(product);

            System.out.println("Product: " + product.getName() + ", Original Price: " + product.getPrice()
                    + ", Discounted Price: " + newPrice);
        }
    }

    public List<Product> getProducts() {
        return products;
    }
}
