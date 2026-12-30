package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import Dao.DaoCls;
import Model.Product;

@WebServlet("/UpdateProduct")
public class UpdateProduct extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		
		
		
		        Product p = new Product();
		        p.setProductId(Integer.parseInt(request.getParameter("productId")));
		        p.setProductName(request.getParameter("productName"));
		        p.setPrice(Double.parseDouble(request.getParameter("price")));
		        p.setQuantity(Double.parseDouble(request.getParameter("quantity")));
		        p.setUnit(request.getParameter("unit"));

		        System.out.println(p);

		        String status = new DaoCls().updateProduct(p);
		        System.out.println(status);

		        response.sendRedirect("admin.jsp");
		    }
		}
	