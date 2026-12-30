package Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import Dao.DaoCls;
import Model.Farmer;
import Model.FarmerLog;

@WebServlet("/FarmerLogin")
public class FarmerLogin extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		System.out.println(email + ":" + password);

		FarmerLog l = new FarmerLog(email, password);
		System.out.println(l);

		DaoCls dc = new DaoCls();
		String status = dc.loginFarmer(l);

		if (status.equals("success")) {
			HttpSession session = request.getSession();
			session.setAttribute("email", email);
			RequestDispatcher rd = request.getRequestDispatcher("farmerDashboard.jsp");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("login.jsp?msg=failed");
			rd.forward(request, response);
		}
	}
}