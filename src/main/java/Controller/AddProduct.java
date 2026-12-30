package Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import Dao.DaoCls;
import Model.Product;

/**
 * Servlet implementation class AddProduct
 */
@WebServlet("/AddProduct")
public class AddProduct extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub

		String productName = request.getParameter("productName");
		double price = Double.parseDouble(request.getParameter("price"));
		double quantity = Double.parseDouble(request.getParameter("quantity"));
		String unit = request.getParameter("unit");

		System.out.println(productName + ":" + price + ":" + quantity + ":" + unit);

		HttpSession session = request.getSession();
		String email = (String) session.getAttribute("email");

		Product p = new Product();
		p.setProductName(productName);
		p.setPrice(price);
		p.setQuantity(quantity);
		p.setUnit(unit);

		System.out.println(p);

		DaoCls dc = new DaoCls();
		String status = dc.addProduct(p, email);

		if (status.equals("success")) {
			RequestDispatcher rd = request.getRequestDispatcher("addProduct.jsp?msg=success");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("addProduct.jsp?msg=failed");
			rd.forward(request, response);
		}
	}

}
