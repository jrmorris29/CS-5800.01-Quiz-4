package Quiz4;

public class SquareAdapter implements PaymentProcessor {
    private SquareGateway squareGateway;
    private String locationID;

    public SquareAdapter(SquareGateway squareGateway, String locationID) {
        this.squareGateway = squareGateway;
        this.locationID = locationID;
    }

    @Override
    public void processPayment(double amount) {
        squareGateway.makePayment(amount, locationID);
    }
}
