package se.chasacademy;

import java.util.Map;


public class ProductCatalog {


    private static final Map<String, Double> USD_PRICES = Map.of(
            "Soda",     7.90,
            "Pepperoni Pizza",   13.90,
            "Hawaii Pizza",  10.90,
            "Fries",   5.90
    );

    public double priceUsd(String productName) {
        Double price = USD_PRICES.get(productName);
        if (price == null) {
            throw new IllegalArgumentException("Unknown product: " + productName);
        }
        return price;
    }
}
