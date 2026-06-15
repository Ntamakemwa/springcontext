package com.SpringBoot.shoppingggg;

import org.springframework.stereotype.Component;

@Component
public class Product {

    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName()  { return name; }
    public double getPrice() { return price; }
    public int getStock()    { return stock; }

    public void displayInfo() {
        System.out.println("Product : " + name);
        System.out.println("Price   : $" + price);
        System.out.println("Stock   : " + stock + " units");
        System.out.println();
    }
}
