package Observer;

public class MainObserver {

    public static void main(String[] args) {

        CurrencyExchange exchange = new CurrencyExchange();

        Observer mobile = new MobileApp();
        Observer site = new Website();
        Observer email = new EmailSubscriber();

        exchange.addObserver(mobile);
        exchange.addObserver(site);
        exchange.addObserver(email);

        exchange.setRate("USD", 475.50);
        exchange.setRate("EUR", 510.30);

        exchange.removeObserver(email);

        exchange.setRate("BTC", 30000000);
    }
}