public class MomoPayment implements PaymentMethod {
    private String phoneNumber;
    private String momoAccountName;
    
    public MomoPayment(String phoneNumber, String momoAccountName) {
        this.phoneNumber = phoneNumber;
        this.momoAccountName = momoAccountName;
    }
    
    @Override
    public boolean pay(double amount) {
        System.out.printf("Dang ket noi voi vi MoMo...%n");
        System.out.printf("So dien thoai: %s%n", maskPhoneNumber());
        System.out.printf("Ten tai khoan: %s%n", momoAccountName);
        System.out.printf("So tien: %.0f VND%n", amount);
        
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Thanh toan MoMo thanh cong!");
        System.out.println("Ma giao dich: MOMO" + System.currentTimeMillis() % 1000000);
        return true;
    }
    
    @Override
    public String getPaymentMethodName() {
        return "Vi MoMo";
    }
    
    private String maskPhoneNumber() {
        if (phoneNumber.length() < 4) {
            return "****";
        }
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(phoneNumber.length() - 3);
    }
    
    public String getPhoneNumber() {
        return phoneNumber;
    }
    
    public String getMomoAccountName() {
        return momoAccountName;
    }
}