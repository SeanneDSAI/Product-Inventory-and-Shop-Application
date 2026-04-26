
public class Clothing extends Product {
    
	private String size;
    private String color;
    
    public Clothing() {
    	
    }

   

	public Clothing(int productID, String productName, double price, int productQty, String size, String color) {
		super(productID, productName, price, productQty);
		this.size = size;
		this.color = color;
	}



	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}
    
    
    
}