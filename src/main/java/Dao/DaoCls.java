package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.x.protobuf.MysqlxCrud.Order;


import Controller.FarmerLogin;
import Model.Customer;
import Model.CustomerLog;
import Model.Farmer;
import Model.FarmerLog;
import Model.Orders;
import Model.Product;
import Utility.DBConnection;

public class DaoCls implements DaoInterface {
	Connection Con = null;
	String status = "false";

	@Override
	public String addfarmer(Farmer f) {
		// TODO Auto-generated method stub
		Con = DBConnection.getConnection();
		try {
			Con = DBConnection.getConnection();
			PreparedStatement ps = Con
					.prepareStatement("insert into farmers(farmer_name,email,mobile,password) values(?,?,?,?)");

			ps.setString(1, f.getFarmerName());
			ps.setString(2, f.getEmail());
			ps.setString(3, f.getMobile());
			ps.setString(4, f.getPassword());

			int n = ps.executeUpdate();
			if (n > 0) {
				status = "success";
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public String loginFarmer(FarmerLog l) {
		status = "false";
		try {
			Con = DBConnection.getConnection();
			PreparedStatement ps = Con.prepareStatement("select * from farmers where email=? and password=?");
			ps.setString(1, l.getEmail());
			ps.setString(2, l.getPassword());

			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				status = "success";
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	@Override
	public String addcustomer(Customer f) {
		Con = DBConnection.getConnection();
		try {
			Con = DBConnection.getConnection();
			PreparedStatement ps = Con
					.prepareStatement("insert into customers(customer_name,email,mobile,password) values(?,?,?,?)");

			ps.setString(1, f.getCustomerName());
			ps.setString(2, f.getEmail());
			ps.setString(3, f.getMobile());
			ps.setString(4, f.getPassword());

			int n = ps.executeUpdate();
			if (n > 0) {
				status = "success";
			}

		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}


	@Override
	public String loginCustomer(CustomerLog l) {
		status = "false";
		try {
			Con = DBConnection.getConnection();
			PreparedStatement ps = Con.prepareStatement("select * from customers where email=? and password=?");
			ps.setString(1, l.getEmail());
			ps.setString(2, l.getPassword());

			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				status = "success";
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return status;
	}

	public String addProduct(Product p, String email) {
	    status = "false";
	    try {
	        Con = DBConnection.getConnection();
	        PreparedStatement ps = Con.prepareStatement(
	            "insert into products(farmer_id,product_name,price,quantity,unit) "
	            + "values((select farmer_id from farmers where email=?),?,?,?,?)");

	        ps.setString(1, email);
	        ps.setString(2, p.getProductName());
	        ps.setDouble(3, p.getPrice());
	        ps.setDouble(4, p.getQuantity());
	        ps.setString(5, p.getUnit());

	        int n = ps.executeUpdate();
	        if (n > 0) {
	            status = "success";
	        }
	    } catch (Exception e) {
	        System.out.println(e);
	    }
	    return status;
	}
	
	public List<Orders> getFarmerOrders(String email) {
	    List<Orders> list = new ArrayList<>();
	    try {
	        Con = DBConnection.getConnection();
	        PreparedStatement ps = Con.prepareStatement(
	            "select o.*, c.customer_name, p.product_name from orders o "
	            + "join customers c on o.customer_id=c.customer_id "
	            + "join products p on o.product_id=p.product_id "
	            + "where o.farmer_id=(select farmer_id from farmers where email=?) "
	            + "order by o.order_id desc");
	        ps.setString(1, email);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Orders o = new Orders();
	            o.setOrderId(rs.getInt("order_id"));
	            o.setCustomerId(rs.getInt("customer_id"));
	            o.setProductId(rs.getInt("product_id"));
	            o.setFarmerId(rs.getInt("farmer_id"));
	            o.setCustomerName(rs.getString("customer_name"));
	            o.setProductName(rs.getString("product_name"));
	            o.setQuantity(rs.getDouble("quantity"));
	            o.setTotalAmount(rs.getDouble("total_amount"));
	            o.setDeliveryAddress(rs.getString("delivery_address"));
	            o.setOrderStatus(rs.getString("order_status"));
	            o.setOrderDate(rs.getString("order_date"));
	            list.add(o);
	        }
	    } catch (Exception e) { System.out.println(e); }
	    return list;
	}
	
	public List<Product> getMyProducts(String email) {
	    List<Product> list = new ArrayList<>();
	    try {
	        Con = DBConnection.getConnection();
	        PreparedStatement ps = Con.prepareStatement(
	            "select * from products where farmer_id="
	            + "(select farmer_id from farmers where email=?)");
	        ps.setString(1, email);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Product p = new Product();
	            p.setProductId(rs.getInt("product_id"));
	            p.setFarmerId(rs.getInt("farmer_id"));
	            p.setProductName(rs.getString("product_name"));
	            p.setPrice(rs.getDouble("price"));
	            p.setQuantity(rs.getDouble("quantity"));
	            p.setUnit(rs.getString("unit"));
	            list.add(p);
	        }
	    } catch (Exception e) { System.out.println(e); }
	    return list;
	}
	
	// update product
	public String updateProduct(Product p) {
	    status = "false";
	    try {
	        Con = DBConnection.getConnection();
	        PreparedStatement ps = Con.prepareStatement(
	            "update products set product_name=?, price=?, quantity=?, unit=? where product_id=?");
	        ps.setString(1, p.getProductName());
	        ps.setDouble(2, p.getPrice());
	        ps.setDouble(3, p.getQuantity());
	        ps.setString(4, p.getUnit());
	        ps.setInt(5, p.getProductId());

	        if (ps.executeUpdate() > 0) {
	            status = "success";
	        }
	    } catch (Exception e) {
	        System.out.println(e);
	    }
	    return status;
	}

	// delete product
	public String deleteProduct(int productId) {
	    status = "false";
	    try {
	        Con = DBConnection.getConnection();
	        PreparedStatement ps = Con.prepareStatement(
	            "delete from products where product_id=?");
	        ps.setInt(1, productId);

	        if (ps.executeUpdate() > 0) {
	            status = "success";
	        }
	    } catch (Exception e) {
	        System.out.println(e);
	    }
	    return status;
	}

	// get one product by id
	public Product getProductById(int productId) {
	    Product p = null;
	    try {
	        Con = DBConnection.getConnection();
	        PreparedStatement ps = Con.prepareStatement(
	            "select * from products where product_id=?");
	        ps.setInt(1, productId);
	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            p = new Product();
	            p.setProductId(rs.getInt("product_id"));
	            p.setFarmerId(rs.getInt("farmer_id"));
	            p.setProductName(rs.getString("product_name"));
	            p.setPrice(rs.getDouble("price"));
	            p.setQuantity(rs.getDouble("quantity"));
	            p.setUnit(rs.getString("unit"));
	        }
	    } catch (Exception e) {
	        System.out.println(e);
	    }
	    return p;
	}
	
	// get all products
	public List<Product> getAllProducts() {

	    List<Product> list = new ArrayList<>();

	    try {
	        Con = DBConnection.getConnection();

	        PreparedStatement ps = Con.prepareStatement(
	            "select * from products");

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Product p = new Product();
	            p.setProductId(rs.getInt("product_id"));
	            p.setFarmerId(rs.getInt("farmer_id"));
	            p.setProductName(rs.getString("product_name"));
	            p.setPrice(rs.getDouble("price"));
	            p.setQuantity(rs.getDouble("quantity"));
	            p.setUnit(rs.getString("unit"));

	            list.add(p);
	        }

	    } catch (Exception e) {
	        System.out.println(e);
	    }

	    return list;
	}
}
