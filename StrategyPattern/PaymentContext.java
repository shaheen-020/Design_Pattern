package StrategyPattern;

interface PaymentStrategy {
    void pay(int amount);
}

class CreditCardPayment implements PaymentStrategy{
    @Override
    public void pay(int amount){
        System.out.println("Payment " + amount + " using credit card !!!");
    }
}

class PayPalPayment implements PaymentStrategy{
    @Override
    public void pay(int amount){
       System.out.println("Payment " + amount + " using paypal payment card !!!");
    }
}
class BkashPayment implements PaymentStrategy{
    @Override
    public void pay(int amount){
        System.out.println("Payment " + amount + " using Bkash !!!");
    }
}
public class PaymentContext {
    private PaymentStrategy paymentStrategy;

    public PaymentContext(PaymentStrategy paymentStrategy){
        this.paymentStrategy = paymentStrategy;
    }

    public void makeAmount(int amount){
        paymentStrategy.pay(amount);
    }

    // main function 

    public static void main(String[] args) {
        PaymentContext context1 = new PaymentContext(new CreditCardPayment());
        context1.makeAmount(1000);

        PaymentContext context2 = new PaymentContext(new PayPalPayment());
        context2.makeAmount(694865);

        PaymentContext context3 = new PaymentContext(new BkashPayment());
        context3.makeAmount(205000);
    }
}
