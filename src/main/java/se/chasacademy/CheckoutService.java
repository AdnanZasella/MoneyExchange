package se.chasacademy;

public class CheckoutService {
    private final ProductCatalog catalog;
    private final ExchangeRateClient rates;

    public CheckoutService(ProductCatalog catalog, ExchangeRateClient rates) {
        this.catalog = catalog;
        this.rates = rates;
    }
    public double totalSek(String product, int qty) {
        if (qty < 0) throw new IllegalArgumentException("qty must be >= 0");
        if (qty == 0) return 0.0;

        double usd = catalog.priceUsd(product);      // hämtar USD-pris
        double rate = rates.getRate("USD", "SEK");   // hämtar växelkurs
        return usd * qty * rate;                     // total SEK
    }

    public double totalCartSek(ShoppingCart cart) {
        if (cart.isEmpty()) return 0.0;

        double rate = rates.getRate("USD", "SEK");
        double totalUsd = 0.0;

        for (var entry : cart.getItems().entrySet()) {
            String product = entry.getKey();
            int qty = entry.getValue();
            double usd = catalog.priceUsd(product);
            totalUsd += usd * qty;
        }

        return totalUsd * rate; // växla hela summan till SEK
    }

}