public abstract class Product {
    protected String productId;
    protected String productName;
    protected double price;
    protected String productType;
    
    public Product(String productId, String productName, double price, String productType) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.productType = productType;
    }
    
    public String getProductId() {
        return productId;
    }
    
    public String getProductName() {
        return productName;
    }
    
    public double getPrice() {
        return price;
    }
    
    public String getProductType() {
        return productType;
    }
    
    public void setProductId(String productId) {
        this.productId = productId;
    }
    
    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public void setProductType(String productType) {
        this.productType = productType;
    }
    
    public abstract void displayProductInfo();
    
    @Override
    public String toString() {
        return String.format("Ma SP: %s, Ten: %s, Gia: %.0f VND, Loai: %s", 
                           productId, productName, price, productType);
    }
}