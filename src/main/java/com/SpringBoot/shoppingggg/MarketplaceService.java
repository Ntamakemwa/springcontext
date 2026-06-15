package com.SpringBoot.shoppingggg;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;


@Component
public class MarketplaceService {

    @Autowired
    @Qualifier("featuredProduct")

    private Product product;

    public void processOrder(String buyerName, int quantity) {
        System.out.println("===== ORDER PROCESSING =====");
        product.displayInfo();
        System.out.println("Buyer    : " + buyerName);
        System.out.println("Quantity : " + quantity);
        System.out.println("Total    : $" + (product.getPrice() * quantity));
        System.out.println("Order placed successfully!");
        System.out.println("============================");
        System.out.println();
    }

    public void showStock() {
        System.out.println("===== STOCK CHECK =====");
        product.displayInfo();
        System.out.println("=======================");
        System.out.println();
    }
}