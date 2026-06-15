package com.SpringBoot.shoppingggg;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class AppConfig {


    @Bean
    public Product featuredProduct() {
        return new Product("Fresh Apples", 2.99, 100);
    }


    @Bean
    public Product discountProduct() {
        return new Product("Bananas", 0.99, 250);
    }


    @Bean
    public MarketplaceService marketplaceService() {
        return new MarketplaceService();
    }
}