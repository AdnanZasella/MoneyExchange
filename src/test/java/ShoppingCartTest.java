
import org.junit.jupiter.api.Test;
import se.chasacademy.ShoppingCart;

import static org.junit.jupiter.api.Assertions.*;

public class ShoppingCartTest {

    @Test
    public void qtyIsNot0() {
        ShoppingCart cart = new ShoppingCart();
        cart.addItem("Fries", 1);
        cart.addItem("Satoshi", 2);
    }

   @Test
    void newCart_isEmpty() {
        ShoppingCart cart = new ShoppingCart();
        assertTrue(cart.isEmpty());
        assertTrue(cart.getItems().isEmpty());
    }
}
