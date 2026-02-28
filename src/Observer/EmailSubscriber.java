package Observer;

public class    EmailSubscriber implements Observer {

    @Override
    public void update(String currency, double rate) {
        System.out.println("Email уведомление: Курс " + currency + " изменился до " + rate);
    }
}