package Quiz4;

public class PayPalGateway {
    public void makePayment(double paymentAmount, String userEmail) {
        System.out.println("Processing PayPal payment of $" + paymentAmount + " for user: " + userEmail);
    }
}

