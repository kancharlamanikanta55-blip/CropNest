package Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import Dao.DaoCls;
import Model.Farmer;

@WebServlet("/FarmerRegistration")
public class FarmerRegistration extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub

		String farmerName = request.getParameter("farmerName");
		String mobile = request.getParameter("mobile");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		System.out.println(farmerName + ":" + mobile + ":" + email + ":" + password);

		Farmer f = new Farmer();
		f.setFarmerName(farmerName);
		f.setMobile(mobile);
		f.setEmail(email);
		f.setPassword(password);

		System.out.println(f);

		DaoCls d = new DaoCls();
		String status = d.addfarmer(f);

		if (status.equals("success")) {
			RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
			rd.forward(request, response);
		}
	}

}
