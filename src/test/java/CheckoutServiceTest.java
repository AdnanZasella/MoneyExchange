import org.junit.jupiter.api.Test;
import se.chasacademy.CheckoutService;
import se.chasacademy.ExchangeRateClient;
import se.chasacademy.FixedExchangeRateClient;
import se.chasacademy.ProductCatalog;
import static org.junit.jupiter.api.Assertions.*;

public class CheckoutServiceTest {

    @Test
    void totalSek_multipliesUsdByQtyAndRate(){
        ProductCatalog catalog = new ProductCatalog();
        ExchangeRateClient rates = new FixedExchangeRateClient(9.44);
        CheckoutService checkout = new CheckoutService(catalog, rates);

        int qty = 2;
        double usd = catalog.priceUsd("Fries");
        double expected = usd * qty* 9.44;
        assertEquals(expected, checkout.totalSek("Fries", 2), 0.00001);
    }
}
