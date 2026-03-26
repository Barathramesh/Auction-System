package Model;

import java.time.LocalDateTime;
import java.util.HashMap;

public class Product {
    public static HashMap<Integer, Product> products = new HashMap<>();

    static int productID = 1;

    private int p_id;
    private int farmer_id;
    private String p_name;
    private String type;
    private int quantity;
    private double base_price;
    public LocalDateTime created_at;
    public LocalDateTime updated_at;

    public Product(int p_id, int farmer_id, String p_name, int quantity, double base_price, String p_type) {
        this.p_id = p_id;
        this.farmer_id = farmer_id;
        this.p_name = p_name;
        this.quantity = quantity;
        this.base_price = base_price;
        this.type = p_type;
        this.created_at = LocalDateTime.now();
        this.updated_at = LocalDateTime.now();
    }

    public double getBase_price() {
        return base_price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "p_id=" + p_id +
                ", p_name='" + p_name + '\'' +
                ", type='" + type + '\'' +
                ", quantity=" + quantity +
                ", base_price=" + base_price +
                ", created_at=" + created_at +
                '}';
    }

    public static Product create(int userId, String productName, int quantity, double price, String type) {
        int id = productID++;
        double tot_price = quantity * price;
        Product product = new Product(id, userId, productName, quantity, tot_price, type);
        products.put(id, product);
        return product;
    }

    public static double getProductPrice(int productId) {
        Product product = products.get(productId);
        if(product != null) {
            return product.getBase_price();
        }
        return 0;
    }
}
