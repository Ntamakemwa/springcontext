package com.SpringBoot.shoppingggg;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {


        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("Spring context started!");
        System.out.println();

        MarketplaceService service = context.getBean(MarketplaceService.class);

        service.showStock();
        service.processOrder("Paccy", 5);
        service.processOrder("Jemi", 3);


        context.close();
        System.out.println("Spring context closed.");
    }
}
