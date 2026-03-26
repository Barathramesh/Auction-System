package View;

import Model.Product;

import java.util.Scanner;

public class ProductView {
    public Scanner scanner = new Scanner(System.in);

    public String getProductName() {
        System.out.println("Enter product name");
        return scanner.nextLine();
    }

    public double getPrice() {
        System.out.println("Enter product price for per Kilogram:");
        return Double.parseDouble(scanner.nextLine());
    }

    public int getQuantity() {
        System.out.println("Enter product quantity in terms Kilograms:");
        return Integer.parseInt(scanner.nextLine());
    }

    public String getType() {
        System.out.println("Enter product type(Vegetables or Fruits): ");
        return scanner.nextLine();
    }

    public void displaySuccess(Product product) {
        System.out.println("The Product has been successfully created!");
        System.out.println(product);
    }
}
