public class Electronics extends Product {
	
    private String brand;
    private String model;

    public Electronics() {
    	
    }

    public Electronics(int productID, String productName, double price, int productQty, String brand, String model) {
		super(productID, productName, price, productQty);
		this.brand = brand;
		this.model = model;
	}

	public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
