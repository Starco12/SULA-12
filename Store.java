package store;

import java.util.ArrayList;

public class Store {

    private ArrayList<Product> products = new ArrayList<>();
    private double totalRevenue = 0;

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added successfully.");
    }

    public void sellProduct(int id, int quantity) {

        for (Product p : products) {

            if (p.getId() == id) {

                if (p.getQuantity() >= quantity) {

                    p.decreaseQuantity(quantity);
                    totalRevenue += quantity * p.getPrice();

                    System.out.println("Sale completed.");

                } else {
                    System.out.println("Not enough stock.");
                }

                return;
            }
        }

        System.out.println("Product not found.");
    }

    public void showAllProducts() {

        if (products.isEmpty()) {
            System.out.println("No products in store.");
            return;
        }

        for (Product p : products) {
            p.displayProduct();
        }
    }

    public void showRevenue() {
        System.out.println("Total Revenue: $" + totalRevenue);
    }
}
