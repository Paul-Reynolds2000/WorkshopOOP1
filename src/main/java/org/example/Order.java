package org.example;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private int id;
    private Customer customer;
    private List<Product> products = new ArrayList<>();
    public Order(int id, Customer customer) {
        this.id = id;
        this.customer = customer;

    }
    public void addProduct(Product product) {
        products.add(product);
    }
    public double calculateTotal() {
        double total = 0;
        for (Product product : products) {
            total += product.getPrice();
        }
        return total;
    }

    public void printSummary() {
        System.out.println("Order ID: " + id);
        System.out.println("Customer: " + customer.getCustomerName());
        System.out.println("Products:");

        for (Product  : products;) {
            System.out.println("- " + product.getName() + ": $" + product.getPrice());
        }
        System.out.println("Total: $" + calculateTotal());
    }
}