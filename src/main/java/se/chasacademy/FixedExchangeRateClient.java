package se.chasacademy;

public class FixedExchangeRateClient implements ExchangeRateClient {

    private double rate = 9.44;


    public FixedExchangeRateClient(double rate) {
        this.rate = rate;
    }

    public double getRate() {
        return rate;
    }


    @Override
    public double getRate(String from, String to) {
        return rate;
    }
}
