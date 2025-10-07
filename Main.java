import java.time.LocalDate;

public class Main {
    private static ProductManager productManager = new ProductManager();
    
    public static void main(String[] args) {
        System.out.println("HE THONG QUAN LY THANH TOAN CUA HANG TRUC TUYEN");
        System.out.println("================================================");
        
        initializeSampleData();
        demoSystem();
    }
    
    private static void initializeSampleData() {
        System.out.println("Dang khoi tao du lieu mau...\n");
        
        ElectronicProduct laptop = new ElectronicProduct("SP001", "Laptop Dell XPS 13", 25000000, "DELL123456789", 24);
        ElectronicProduct phone = new ElectronicProduct("SP002", "iPhone 14 Pro", 30000000, "IPHONE987654321", 12);
        ElectronicProduct tablet = new ElectronicProduct("SP003", "iPad Air", 18000000, "IPAD456789123", 12);
        
        productManager.addProduct(laptop);
        productManager.addProduct(phone);
        productManager.addProduct(tablet);
        
        FoodProduct bread = new FoodProduct("SP004", "Banh mi sandwich", 25000, LocalDate.now().plusDays(3));
        FoodProduct milk = new FoodProduct("SP005", "Sua tuoi Vinamilk", 35000, LocalDate.now().plusDays(7));
        FoodProduct expiredFood = new FoodProduct("SP006", "Banh keo (het han)", 15000, LocalDate.now().minusDays(1));
        
        productManager.addProduct(bread);
        productManager.addProduct(milk);
        productManager.addProduct(expiredFood);
        
        System.out.println("Da khoi tao du lieu mau thanh cong!\n");
    }
    
    private static void demoSystem() {
        productManager.displayAllProducts();
        
        System.out.println("\nDEMO DON HANG 1: THANH TOAN TIEN MAT");
        demoOrder1();
        
        System.out.println("\nDEMO DON HANG 2: THANH TOAN THE TIN DUNG");
        demoOrder2();
        
        System.out.println("\nDEMO DON HANG 3: THANH TOAN MOMO");
        demoOrder3();
        
        System.out.println("\nDEMO DON HANG 4: THANH TOAN CHUYEN KHOAN (MO RONG)");
        demoOrder4();
        
        System.out.println("\nDEMO CAC TRUONG HOP LOI");
        demoErrorCases();
    }
    
    private static void demoOrder1() {
        Order order1 = new Order("ORD001", "Nguyen Van A");
        
        order1.addProduct(productManager.findProductById("SP004"));
        order1.addProduct(productManager.findProductById("SP005"));
        
        PaymentMethod cashPayment = new CashPayment();
        order1.setPaymentMethod(cashPayment);
        
        order1.checkout();
    }
    
    private static void demoOrder2() {
        Order order2 = new Order("ORD002", "Nguyen Van B");
        
        order2.addProduct(productManager.findProductById("SP001"));
        
        PaymentMethod creditCardPayment = new CreditCardPayment("1234567890123456", "Nguyen Van B");
        order2.setPaymentMethod(creditCardPayment);
        
        order2.checkout();
    }
    
    private static void demoOrder3() {
        Order order3 = new Order("ORD003", "Tran Thi C");
        
        order3.addProduct(productManager.findProductById("SP002"));
        order3.addProduct(productManager.findProductById("SP003"));
        
        PaymentMethod momoPayment = new MomoPayment("0987654321", "Tran Thi C");
        order3.setPaymentMethod(momoPayment);
        
        order3.checkout();
    }
    
    private static void demoOrder4() {
        Order order4 = new Order("ORD004", "Le Van D");
        
        order4.addProduct(productManager.findProductById("SP001"));
        order4.addProduct(productManager.findProductById("SP004"));
        
        PaymentMethod bankTransferPayment = new BankTransferPayment("Vietcombank", "1234567890", "Le Van D");
        order4.setPaymentMethod(bankTransferPayment);
        
        order4.checkout();
    }
    
    private static void demoErrorCases() {
        System.out.println("\n1. Don hang trong:");
        Order emptyOrder = new Order("ORD005", "Khach hang E");
        emptyOrder.setPaymentMethod(new CashPayment());
        emptyOrder.checkout();
        
        System.out.println("\n2. Chua chon phuong thuc thanh toan:");
        Order orderWithoutPayment = new Order("ORD006", "Khach hang F");
        orderWithoutPayment.addProduct(productManager.findProductById("SP005"));
        orderWithoutPayment.checkout();
        
        System.out.println("\n3. San pham het han:");
        Product expiredProduct = productManager.findProductById("SP006");
        if (expiredProduct != null) {
            expiredProduct.displayProductInfo();
        }
    }
}