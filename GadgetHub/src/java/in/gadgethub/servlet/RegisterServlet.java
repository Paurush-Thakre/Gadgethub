package in.gadgethub.servlet;

import java.io.IOException;

import in.gadgethub.dao.impl.UserDaoImpl;
import in.gadgethub.pojo.UserPojo;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public RegisterServlet() {
		super();
	}

	protected void processRequest(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String username = request.getParameter("username");
		String email = request.getParameter("email");
		String address = request.getParameter("address");
		String mobile = request.getParameter("mobile");
		String password = request.getParameter("password");
		String confpassword = request.getParameter("cpassword");

		// 🛑 Fix: Convert pincode to int safely
		int pincode = 0;
		try {
			pincode = Integer.parseInt(request.getParameter("pincode"));
		} catch (NumberFormatException e) {
			RequestDispatcher rd = request.getRequestDispatcher("register.jsp?message=Invalid pincode format");
			rd.forward(request, response);
			return;
		}

		// Password confirmation check
		if (!confpassword.equals(password)) {
			RequestDispatcher rd = request.getRequestDispatcher("register.jsp?message=Password does not match");
			rd.forward(request, response);
			return;
		}

		// Create User object and set values
		UserPojo user = new UserPojo();
		user.setUsername(username);
		user.setUseremail(email);
		user.setAddress(address);
		user.setMobile(mobile);
		user.setPassword(password);
		user.setPincode(pincode);

		// Save user using DAO
		UserDaoImpl userdao = new UserDaoImpl();
		String status = userdao.registerUser(user);

		// Redirect to login with status message
		RequestDispatcher rd = request.getRequestDispatcher("login.jsp?message=" + status);
		rd.forward(request, response);
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		processRequest(request, response);
	}

	@Override
	public String getServletInfo() {
		return "Handles user registration";
	}
}
