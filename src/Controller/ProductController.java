package Controller;

import Model.Product;
import Model.User;
import View.ProductView;

public class ProductController {
    private final ProductView view = new ProductView();

    public ProductController() {
    }

    public void createProduct(User user) {
        String type = view.getType();
        String product_name = view.getProductName();
        int quantity = view.getQuantity();
        double price = view.getPrice();

        Product product = Product.create(user.getUserId(), product_name, quantity, price, type);
        view.displaySuccess(product);
    }
}
