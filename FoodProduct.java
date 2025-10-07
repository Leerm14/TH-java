import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FoodProduct extends Product {
    private LocalDate expiryDate;
    
    public FoodProduct(String productId, String productName, double price, 
                      LocalDate expiryDate) {
        super(productId, productName, price, "Thuc pham");
        this.expiryDate = expiryDate;
    }
    
    public LocalDate getExpiryDate() {
        return expiryDate;
    }
    
    public void setExpiryDate(LocalDate expiryDate) {
        this.expiryDate = expiryDate;
    }
    
    public boolean isExpired() {
        return LocalDate.now().isAfter(expiryDate);
    }
    
    @Override
    public void displayProductInfo() {
        System.out.println(toString());
        if (isExpired()) {
            System.out.println("*** CANH BAO: San pham da het han su dung! ***");
        }
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String status = isExpired() ? " (Het han)" : " (Con han)";
        return super.toString() + String.format(", HSD: %s%s", 
                                              expiryDate.format(formatter), status);
    }
}