public class Product {
    private int productID;
    private String productName;
    private double price;
    private int productQty;
    
    public Product() {
    	
    }

    public Product(int productID, String productName, double price) {
        this.productID = productID;
        this.productName = productName;
        this.price = price;
    }


    public Product(int productID, String productName, double price, int productQty) {
		super();
		this.productID = productID;
		this.productName = productName;
		this.price = price;
		this.productQty = productQty;
	}

	public int getProductID() {
        return productID;
    }

    public int getProductQty() {
		return productQty;
	}

	public void setProductQty(int productQty) {
		this.productQty = productQty;
	}

	public void setProductID(int productID) {
        this.productID = productID;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}

