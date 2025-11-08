package Quiz4;

public class StripeGateway {
    public void makePayment(double paymentAmount, String cardholderName, String cardNumber, String expirationDate) {
        System.out.println("Processing Stripe payment of $" + paymentAmount +
                " for cardholder: " + cardholderName +
                " (Card: " + cardNumber + ", Exp: " + expirationDate + ")");
    }
}
