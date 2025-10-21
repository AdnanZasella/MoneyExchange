package se.chasacademy;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Skapa katalog, växelkurs och checkoutservice
        ProductCatalog catalog = new ProductCatalog();
        ExchangeRateClient rateClient = new FixedExchangeRateClient(9.44); // 1 USD = 9.44 SEK
        CheckoutService checkout = new CheckoutService(catalog, rateClient);
        ShoppingCart cart = new ShoppingCart();

        System.out.println("Välkommen till minibutiken!");
        System.out.println("Tillgängliga produkter:");
        System.out.println("Soda, Pepperoni Pizza, Hawaii Pizza, Fries");
        System.out.println("Skriv produktnamn (eller 'klar' för att avsluta):");

        while (true) {
            System.out.print("Produkt: ");
            String product = scanner.nextLine().trim();
            if (product.equalsIgnoreCase("klar")) break;

            try {
                System.out.print("Antal: ");
                int quantity = Integer.parseInt(scanner.nextLine().trim());

                cart.addItem(product, quantity);
                System.out.println(quantity + " st " + product + " har lagts till i kundvagnen.");
            } catch (NumberFormatException e) {
                System.out.println("Fel: Ange ett giltigt antal.");
            } catch (IllegalArgumentException e) {
                System.out.println("Fel: " + e.getMessage());
            }
        }

        if (cart.isEmpty()) {
            System.out.println("Kundvagnen är tom. Ingen total att räkna ut.");
        } else {
            double totalSek = checkout.totalCartSek(cart);
            System.out.printf("Totalt pris i SEK: %.2f%n", totalSek);
            System.out.println("Tack för ditt köp!");
        }

        scanner.close();
    }
}