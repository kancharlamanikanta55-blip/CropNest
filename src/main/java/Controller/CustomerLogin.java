package Controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import Dao.DaoCls;
import Model.CustomerLog;

@WebServlet("/CustomerLogin")
public class CustomerLogin extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");
        System.out.println(email + ":" + password);

        CustomerLog l = new CustomerLog(email, password);
        System.out.println(l);

        DaoCls dc = new DaoCls();
        String status = dc.loginCustomer(l);
        System.out.println(status);

        if (status.equals("success")) {
            HttpSession session = request.getSession();
            session.setAttribute("customerEmail", email);

            RequestDispatcher rd = request.getRequestDispatcher("myProducts.jsp");
            rd.forward(request, response);
        } else {
            RequestDispatcher rd = request.getRequestDispatcher("CusLogin.jsp?msg=failed");
            rd.forward(request, response);
        }
    }
}