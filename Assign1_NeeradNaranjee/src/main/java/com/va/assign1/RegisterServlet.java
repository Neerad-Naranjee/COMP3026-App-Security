package com.va.assign1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Servlet implementation class RegisterServlet
 */
@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public RegisterServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String userID = request.getParameter("UserID");
		String password = request.getParameter("Password");
		String name = request.getParameter("Name");
		String address = request.getParameter("Address");
		String country = request.getParameter("Country");
		String zip = request.getParameter("Zip");
		String email = request.getParameter("Email");
		String sex = request.getParameter("Sex");
		String[] language = request.getParameterValues("Language");
		String about = request.getParameter("About");
		
		if (userID == null || userID.length() < 5 || userID.length() > 12) {
			response.getWriter().println("ID must be between 5 and 12 characters");
		}
		
		if (password == null || password.length() < 7 || password.length() > 12) {
			response.getWriter().println("Password must be between 7 and 12 characters");
		}
		
		if (name == null || !name.matches("[a-zA-Z]+")) {
			response.getWriter().println("Name should have alphabets only");
		}


		RegisterForm rf = new RegisterForm();
		rf.setUserID(userID);
		rf.setPassword(password);
		rf.setName(name);
		rf.setAddress(address);
		rf.setCountry(country);
		rf.setZip(zip);
		rf.setEmail(email);
		rf.setSex(sex);
		rf.setLanguage(language);
		rf.setAbout(about);

		// Debug output
		System.out.println("UserID: " + userID);
		System.out.println("Email: " + email);
		System.out.println("Sex: " + sex);
	}

}
