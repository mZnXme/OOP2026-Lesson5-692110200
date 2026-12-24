package com.campus.shop.app;

import com.campus.shop.model.Customer;
import com.campus.shop.model.Product;
import com.campus.shop.model.Shop;

public class Main {
    public static void main(String[] args) {
        Product p1 = new Product("P001", "Notebook", 59.5, 20, "Stationery");
        Product p2 = new Product("P002", "Pen", 15.0);
        Product p3 = new Product("P003", "Bag", -250.0, 3, "Bags");

        System.out.println("Products created: " + Product.getTotalProducts());
        System.out.println("Bag price: " + p3.getPrice());
        p3.setPrice(250.0);
        System.out.println("Bag price: " + p3.getPrice());

        System.out.println("Sold 25 notebooks: " + p1.sell(25));
        System.out.println("Sold 5 notebooks: " + p1.sell(5));
        System.out.println("Notebook stock: " + p1.getStock());

        Shop shop = new Shop("Campus Store");
        shop.addProduct(p1);
        shop.addProduct(p2);
        shop.addProduct(p3);
        shop.printSummary();

        Customer somchai = new Customer("Somchai", 120);
        Customer suda = new Customer("Suda");
        suda.addPoints(1500);
        System.out.println(somchai);
        System.out.println(suda);
        System.out.println("Customers: " + Customer.getTotalCustomers());
    }
}
