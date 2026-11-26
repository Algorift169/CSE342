package november26;

import java.util.ArrayList;
import java.util.Scanner;

/*

2. Develop an online shopping product management program using an ArrayList to store
product information. Create a class Product containing productId, productName, and
price.
Implement the following functionalities:
● Add new products to the collection.
● Display all available products.
● Search for a product using its ID.
● Remove a product using its ID.
● Display the total number of products available in the collection.

*/

class Product {
    int productId;
    String productName;
    double price;

    private Product() {
        this.productId = 0;
        this.productName = "";
        this.price = 0.0;
    }

    Product(int productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    void display() {
        System.out.println("-----------------------------------");
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("-----------------------------------");
    }
}

public class ProductManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();

        while (true) {
            System.out.println("\n===== PRODUCT MANAGEMENT =====");
            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Remove Product by ID");
            System.out.println("5. Total Number of Products");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Product Price: ");
                    double price = sc.nextDouble();

                    products.add(new Product(id, name, price));

                    System.out.println("Product added successfully!");
                    break;

                case 2:
                    if (products.isEmpty()) {
                        System.out.println("No products available.");
                    } else {
                        System.out.println("\n--- Available Products ---");

                        for (Product p : products) {
                            p.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to search: ");
                    id = sc.nextInt();

                    boolean found = false;

                    for (Product p : products) {
                        if (p.productId == id) {
                            System.out.println("Product found!");
                            p.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Product ID to remove: ");
                    id = sc.nextInt();

                    found = false;

                    for (int i = 0; i < products.size(); i++) {
                        if (products.get(i).productId == id) {
                            products.remove(i);
                            System.out.println("Product removed successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product not found!");
                    }
                    break;

                case 5:
                    System.out.println("Total Products: " + products.size());
                    break;

                case 6:
                    System.out.println("Program terminated.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
