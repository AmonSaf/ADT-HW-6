package Observer;

public class Website implements Observer {

    @Override
    public void update(String currency, double rate) {
        System.out.println("Веб-сайт обновлен: " + currency + " = " + rate);
    }
}