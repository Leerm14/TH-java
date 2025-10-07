public class CreditCardPayment implements PaymentMethod {
    private String cardNumber;
    private String cardHolderName;
    
    public CreditCardPayment(String cardNumber, String cardHolderName) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
    }
    
    @Override
    public boolean pay(double amount) {
        System.out.printf("So the: %s%n", maskCardNumber());
        System.out.printf("Chu the: %s%n", cardHolderName);
        System.out.printf("So tien: %.0f VND%n", amount);
        System.out.println("Thanh toan bang the tin dung thanh cong!");
        return true;
    }
    
    @Override
    public String getPaymentMethodName() {
        return "The tin dung";
    }
    
    private String maskCardNumber() {
        if (cardNumber.length() < 4) {
            return "****";
        }
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
    
    public String getCardNumber() {
        return cardNumber;
    }
    
    public String getCardHolderName() {
        return cardHolderName;
    }
}