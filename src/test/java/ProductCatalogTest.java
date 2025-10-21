import org.junit.jupiter.api.Test;
import se.chasacademy.ProductCatalog;

import static org.junit.jupiter.api.Assertions.*;

public class ProductCatalogTest {

    @Test
    void returnsCorrectPrice1 (){
        ProductCatalog catalog = new ProductCatalog();

        assertEquals(7.90, catalog.priceUsd("Soda"));
    }

    @Test
    void returnsCorrectPrice2 (){
        ProductCatalog catalog = new ProductCatalog();

        assertEquals(10.90, catalog.priceUsd("Hawaii Pizza"));
    }

    @Test
    void returnsCorrectPrice3 (){
        ProductCatalog catalog = new ProductCatalog();

        assertEquals(13.90, catalog.priceUsd("Pepperoni Pizza"));
    }
    @Test
    void returnscorrectPrice4 (){
        ProductCatalog catalog = new ProductCatalog();

        assertEquals(5.90, catalog.priceUsd("Fries"));
    }

    @Test
    void returnsIncorrectPrice (){
        ProductCatalog catalog = new ProductCatalog();

        assertEquals(5.40, catalog.priceUsd("Fries"));
    }

}
