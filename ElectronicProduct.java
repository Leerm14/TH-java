public class ElectronicProduct extends Product {
    private String imei;
    private int warrantyPeriod;
    
    public ElectronicProduct(String productId, String productName, double price, 
                           String imei, int warrantyPeriod) {
        super(productId, productName, price, "Dien tu");
        this.imei = imei;
        this.warrantyPeriod = warrantyPeriod;
    }
    
    public String getImei() {
        return imei;
    }
    
    public void setImei(String imei) {
        this.imei = imei;
    }
    
    public int getWarrantyPeriod() {
        return warrantyPeriod;
    }
    
    public void setWarrantyPeriod(int warrantyPeriod) {
        this.warrantyPeriod = warrantyPeriod;
    }
    
    @Override
    public void displayProductInfo() {
        System.out.println(toString());
        System.out.printf("IMEI: %s, Bao hanh: %d thang%n", imei, warrantyPeriod);
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(", IMEI: %s, Bao hanh: %d thang", 
                                              imei, warrantyPeriod);
    }
}