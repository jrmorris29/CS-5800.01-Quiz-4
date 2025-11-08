package Quiz4;

public class Driver {
     public static void main(String[] args) {

        PayPalGateway paypal = new PayPalGateway();
        PaymentProcessor paypalAdapter = new PayPalAdapter(paypal, "jack@hotmail.com");
        paypalAdapter.processPayment(150.00);

        StripeGateway stripe = new StripeGateway();
        PaymentProcessor stripeAdapter = new StripeAdapter(stripe, "Jack Morris", "1234-5678-9876-5432", "12/27");
        stripeAdapter.processPayment(245.75);

        SquareGateway square = new SquareGateway();
        PaymentProcessor squareAdapter = new SquareAdapter(square, "LOC-187");
        squareAdapter.processPayment(89.99);
    }
}
