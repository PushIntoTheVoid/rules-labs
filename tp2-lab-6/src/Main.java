public class Main {
    public static void main(String[] args) throws Exception {
        Store store = new Store();

        store.addProduct(new Electronic("Laptop", 1000.0));
        store.addProduct(new Electronic("Smartphone", 500.0));

        Discountable discount = product -> product.getPrice() * 0.9;
        store.applyDiscount(discount);

        Discountable fiftyDollarsDiscount = product -> product.getPrice() - 50.0;
        store.applyDiscount(fiftyDollarsDiscount);

        store.addProduct(new Accessory("Headphones", 200.0));
        store.addProduct(new Accessory("Mouse", 50.0));
        store.applyDiscount(discount);
        store.applyDiscount(fiftyDollarsDiscount);
    }
}
