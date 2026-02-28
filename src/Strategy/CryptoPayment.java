package Strategy;

public class CryptoPayment implements PaymentStrategy {
    private String walletAdress;

    public CryptoPayment(String walletAdress){
        this.walletAdress = walletAdress;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата " + amount + " через криптокошелек: " + walletAdress);
    }
}
