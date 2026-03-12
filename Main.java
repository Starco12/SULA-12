package store;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Store store = new Store();
        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n STORE MENU ");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Sell product");
            System.out.println("4. Show total revenue");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = scanner.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter product ID: ");
                    int id = scanner.nextInt();

                    scanner.nextLine();

                    System.out.print("Enter product name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter price: ");
                    double price = scanner.nextDouble();

                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();

                    Product product = new Product(id, name, price, quantity);
                    store.addProduct(product);

                    break;

                case 2:

                    store.showAllProducts();
                    break;

                case 3:

                    System.out.print("Enter product ID: ");
                    int sellId = scanner.nextInt();

                    System.out.print("Enter quantity: ");
                    int sellQuantity = scanner.nextInt();

                    store.sellProduct(sellId, sellQuantity);

                    break;

                case 4:

                    store.showRevenue();
                    break;

                case 5:

                    System.out.println("Exiting program...");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}