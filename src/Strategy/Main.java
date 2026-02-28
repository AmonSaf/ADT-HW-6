package Strategy;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        PaymentContext context = new PaymentContext();

        System.out.println("Выберите способ оплаты:");
        System.out.println("1 - Карта");
        System.out.println("2 - PayPal");
        System.out.println("3 - Криптовалюта");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                context.setStrategy(new CreditCardPayment("1337-1488", "Аманат"));
                break;
            case 2:
                context.setStrategy(new PayPalPayment("amanatsafin07@email.com"));
                break;
            case 3:
                context.setStrategy(new CryptoPayment("0xABC123"));
                break;
            default:
                System.out.println("Неверный выбор.");
                return;
        }

        context.executePayment(1000);
    }
}