package Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import Dao.DaoCls;
import Model.Customer;
import Model.Farmer;

@WebServlet("/CustomerRegistration")
public class CustomerRegistration extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		

		String customerName = request.getParameter("customerName");
		String mobile = request.getParameter("mobile");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		System.out.println(customerName + ":" + mobile + ":" + email + ":" + password);

		Customer f = new Customer();
		f.setCustomerName(customerName);
		f.setMobile(mobile);
		f.setEmail(email);
		f.setPassword(password);

		System.out.println(f);

		DaoCls d = new DaoCls();
		String status = d.addcustomer(f);

		if (status.equals("success")) {
			RequestDispatcher rd = request.getRequestDispatcher("CusLogin.jsp");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("CusIndex.jsp");
			rd.forward(request, response);
		}
	}

}
