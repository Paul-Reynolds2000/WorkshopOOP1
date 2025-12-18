package org.example;

public class App {


    static void main() {

        // Initialize customer object
        Customer paul = new Customer(1, "Paul", "paul@test.se");

        // Initialize product1 - LAPTOP
        Product laptop = new Product(1, "Laptop", 15000.00);

        // Initialize product2 - mobile
        Product mobile = new Product(2, "Mobile", 8000.00);

        // Initialize product3 - USB
        Product usb = new Product(3, "USB", 150.00);

        // Initialize order object
        Order orderForPaul = new Order(1, paul);
        orderForPaul.addProduct(laptop);
        orderForPaul.addProduct(mobile);
        orderForPaul.addProduct(usb);

        // Print order summary
        orderForPaul.printSummary();

    }

}