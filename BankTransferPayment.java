public class BankTransferPayment implements PaymentMethod {
    private String bankName;
    private String accountNumber;
    private String accountHolderName;
    
    public BankTransferPayment(String bankName, String accountNumber, String accountHolderName) {
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
    }
    
    @Override
    public boolean pay(double amount) {
        System.out.printf("Dang thuc hien chuyen khoan ngan hang...%n");
        System.out.printf("Ngan hang: %s%n", bankName);
        System.out.printf("So tai khoan: %s%n", maskAccountNumber());
        System.out.printf("Chu tai khoan: %s%n", accountHolderName);
        System.out.printf("So tien: %.0f VND%n", amount);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        System.out.println("Chuyen khoan thanh cong!");
        System.out.println("Ma giao dich: TXN" + System.currentTimeMillis() % 1000000);
        return true;
    }
    
    @Override
    public String getPaymentMethodName() {
        return "Chuyen khoan ngan hang";
    }
    
    private String maskAccountNumber() {
        if (accountNumber.length() < 4) {
            return "****";
        }
        return "****" + accountNumber.substring(accountNumber.length() - 4);
    }
    
    public String getBankName() {
        return bankName;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
}