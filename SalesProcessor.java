/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Main class to process sales and generate customer bills and product totals
 * @author priya
 */
public class SalesProcessor {

    public static void main(String[] args) {
        Map<Integer, Customer> customers = new HashMap<>();
        Map<Integer, Product> products = new HashMap<>();

        try (Scanner scanner = new Scanner(new File("Sales.txt"))) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(" ");

                int customerId = Integer.parseInt(parts[0]);
                String firstName = parts[1];
                String lastName = parts[2];
                int productId = Integer.parseInt(parts[3]);
                String productName = parts[4];
                double price = Double.parseDouble(parts[5]);
                int quantity = Integer.parseInt(parts[6]);

                // Update customer
                customers.putIfAbsent(customerId, new Customer(customerId, firstName, lastName));
                customers.get(customerId).addToBill(price * quantity);

                // Update product
                products.putIfAbsent(productId, new Product(productId, productName));
                products.get(productId).addSold(quantity);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Sales.txt not found.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Print customers
        System.out.println("Customers:");
        for (Customer c : customers.values()) {
            System.out.println(c);
        }

        // Print products
        System.out.println("\nProducts:");
        for (Product p : products.values()) {
            System.out.println(p);
        }
    }
}
