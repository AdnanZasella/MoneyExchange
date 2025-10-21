package se.chasacademy;

import java.util.HashMap;
import java.util.Map;

    public class ShoppingCart {
        private final Map<String, Integer> items = new HashMap<>();

        public void addItem(String product, int quantity) {
            if (quantity <= 0) throw new IllegalArgumentException("Quantity must be > 0");
            items.merge(product, quantity, Integer::sum); // lägger till eller ökar antal
        }

        public Map<String, Integer> getItems() {
            return items;
        }

        public boolean isEmpty() {
            return items.isEmpty();
        }

        public void clear() {
            items.clear();
        }

    }



