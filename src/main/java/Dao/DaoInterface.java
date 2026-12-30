package Dao;

import java.util.List;

import Model.Customer;
import Model.CustomerLog;
import Model.Farmer;
import Model.FarmerLog;
import Model.Orders;
import Model.Product;

public interface DaoInterface {

	
	public String addfarmer(Farmer f);
	
	public String loginFarmer(FarmerLog l);
	
	public String addcustomer( Customer f);
	
	public String loginCustomer(CustomerLog l);
	
	public String addProduct(Product p, String email);
	
	public List<Orders> getFarmerOrders(String email);
	
	public List<Product> getMyProducts(String email);
	
	public String updateProduct(Product p);
	
	public String deleteProduct(int productId);
	
	public Product getProductById(int productId);
	
	public List<Product> getAllProducts();

}
