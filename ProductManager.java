import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    private List<Product> productList;
    
    public ProductManager() {
        this.productList = new ArrayList<>();
    }
    
    public void addProduct(Product product) {
        if (product != null) {
            productList.add(product);
            System.out.printf("Da them san pham: %s%n", product.getProductName());
        }
    }
    
    public Product findProductById(String productId) {
        for (Product product : productList) {
            if (product.getProductId().equals(productId)) {
                return product;
            }
        }
        return null;
    }
    
    public void displayAllProducts() {
        System.out.println("\n=== DANH SACH SAN PHAM ===");
        if (productList.isEmpty()) {
            System.out.println("Chua co san pham nao.");
        } else {
            for (int i = 0; i < productList.size(); i++) {
                System.out.printf("%d. ", i + 1);
                productList.get(i).displayProductInfo();
                System.out.println();
            }
        }
        System.out.println("========================");
    }
    
    public List<Product> getAllProducts() {
        return new ArrayList<>(productList);
    }
    
    public boolean removeProduct(String productId) {
        Product product = findProductById(productId);
        if (product != null) {
            productList.remove(product);
            System.out.printf("Da xoa san pham: %s%n", product.getProductName());
            return true;
        }
        System.out.printf("Khong tim thay san pham co ma: %s%n", productId);
        return false;
    }
    
    public int getProductCount() {
        return productList.size();
    }
}