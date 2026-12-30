package Model;

public class Orders {
	int orderId;
	int customerId;
	int productId;
	int farmerId;
	String customerName;
	String productName;
	double quantity;
	double totalAmount;
	String deliveryAddress;
	String orderStatus;
	String orderDate;
	public Orders() {
		super();
		this.orderId = orderId;
		this.customerId = customerId;
		this.productId = productId;
		this.farmerId = farmerId;
		this.customerName = customerName;
		this.productName = productName;
		this.quantity = quantity;
		this.totalAmount = totalAmount;
		this.deliveryAddress = deliveryAddress;
		this.orderStatus = orderStatus;
		this.orderDate = orderDate;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getCustomerId() {
		return customerId;
	}
	public void setCustomerId(int customerId) {
		this.customerId = customerId;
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
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getProductName() {
		return productName;
	}
	public void setProductName(String productName) {
		this.productName = productName;
	}
	public double getQuantity() {
		return quantity;
	}
	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}
	public double getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getDeliveryAddress() {
		return deliveryAddress;
	}
	public void setDeliveryAddress(String deliveryAddress) {
		this.deliveryAddress = deliveryAddress;
	}
	public String getOrderStatus() {
		return orderStatus;
	}
	public void setOrderStatus(String orderStatus) {
		this.orderStatus = orderStatus;
	}
	public String getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}
	@Override
	public String toString() {
		return "Orders [orderId=" + orderId + ", customerId=" + customerId + ", productId=" + productId + ", farmerId="
				+ farmerId + ", customerName=" + customerName + ", productName=" + productName + ", quantity="
				+ quantity + ", totalAmount=" + totalAmount + ", deliveryAddress=" + deliveryAddress + ", orderStatus="
				+ orderStatus + ", orderDate=" + orderDate + "]";
	}
	
	
}
