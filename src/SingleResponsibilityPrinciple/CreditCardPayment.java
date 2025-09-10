package SingleResponsibilityPrinciple;

public class CreditCardPayment implements Payment {
    private String cardNumber;
    private String expiryDate;

    public CreditCardPayment(String cardNumber, String expiryDate) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
    }

    @Override
    public boolean isValid() {
        // Basic validation (you can expand this)
        return cardNumber != null && cardNumber.length() == 16;
    }

    @Override
    public void process() {
        System.out.println("Credit card payment processed for card ending in " +
            cardNumber.substring(cardNumber.length() - 4));
    }
}
