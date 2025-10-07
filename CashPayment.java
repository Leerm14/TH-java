public class CashPayment implements PaymentMethod {
    
    @Override
    public boolean pay(double amount) {
        System.out.printf("Thanh toan tien mat: %.0f VND%n", amount);
        System.out.println("Thanh toan tien mat thanh cong!");
        return true;
    }
    
    @Override
    public String getPaymentMethodName() {
        return "Tien mat";
    }
}