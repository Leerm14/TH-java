import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String orderId;
    private String customerName;
    private LocalDateTime orderDate;
    private List<Product> products;
    private PaymentMethod paymentMethod;
    
    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.orderDate = LocalDateTime.now();
        this.products = new ArrayList<>();
    }
    
    public void addProduct(Product product) {
        if (product != null) {
            products.add(product);
            System.out.printf("Da them san pham: %s%n", product.getProductName());
        }
    }
    
    public boolean removeProduct(String productId) {
        return products.removeIf(product -> product.getProductId().equals(productId));
    }
    
    public double calculateTotal() {
        return products.stream().mapToDouble(Product::getPrice).sum();
    }
    
    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
    
    private String repeat(String str, int times) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }
    
    public boolean checkout() {
        if (products.isEmpty()) {
            System.out.println("Khong the thanh toan: Don hang trong!");
            return false;
        }
        
        if (paymentMethod == null) {
            System.out.println("Khong the thanh toan: Chua chon phuong thuc thanh toan!");
            return false;
        }
        
        double totalAmount = calculateTotal();
        
        System.out.println(repeat("=", 50));
        System.out.println("HOA DON THANH TOAN");
        System.out.println(repeat("=", 50));
        displayOrderInfo();
        System.out.println(repeat("-", 50));
        
        System.out.printf("Khach hang: %s%n", customerName);
        System.out.printf("Tong tien: %.0f VND%n", totalAmount);
        System.out.printf("Phuong thuc thanh toan: %s%n", paymentMethod.getPaymentMethodName());
        System.out.println(repeat("-", 50));
        
        boolean success = paymentMethod.pay(totalAmount);
        
        if (success) {
            System.out.println(repeat("=", 50));
            System.out.println("THANH TOAN THANH CONG!");
            System.out.println("Cam on quy khach da mua hang!");
        } else {
            System.out.println("THANH TOAN THAT BAI!");
        }
        System.out.println(repeat("=", 50));
        
        return success;
    }
    
    public void displayOrderInfo() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        
        System.out.printf("Ma don hang: %s%n", orderId);
        System.out.printf("Khach hang: %s%n", customerName);
        System.out.printf("Ngay dat: %s%n", orderDate.format(formatter));
        System.out.println("Danh sach san pham:");
        
        if (products.isEmpty()) {
            System.out.println("  (Don hang trong)");
        } else {
            for (int i = 0; i < products.size(); i++) {
                Product product = products.get(i);
                System.out.printf("  %d. %s%n", i + 1, product.toString());
            }
            System.out.printf("Tong tien: %.0f VND%n", calculateTotal());
        }
    }
    public String getOrderId() {
        return orderId;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public LocalDateTime getOrderDate() {
        return orderDate;
    }
    
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }
    
    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }
    
    public int getProductCount() {
        return products.size();
    }
}