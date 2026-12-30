package Model;

public class Product {

	int productId;
	int farmerId;
	String productName;
	double price;
	double quantity;
	String unit;
	public Product() {
		super();
		this.productId = productId;
		this.farmerId = farmerId;
		this.productName = productName;
		this.price = price;
		this.quantity = quantity;
		this.unit = unit;
	}
	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public int getFarmerId() {
		return farmerId;
	}
	public void setFarmerId(int farmerId) {
		this.farmerId = farmerId;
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
	public double getQuantity() {
		return quantity;
	}
	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
	public String getUnit() {
		return unit;
	}
	public void setUnit(String unit) {
		this.unit = unit;
	}
	@Override
	public String toString() {
		return "Product [productId=" + productId + ", farmerId=" + farmerId + ", productName=" + productName
				+ ", price=" + price + ", quantity=" + quantity + ", unit=" + unit + "]";
	}
	
}
