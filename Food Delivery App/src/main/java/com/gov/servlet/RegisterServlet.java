package com.gov.servlet;

import java.io.IOException;

import com.gov.daoimpl.UserDAOImpl;
import com.gov.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/register")
public class RegisterServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String userName = req.getParameter("userName");
		String password = req.getParameter("password");
		String email = req.getParameter("email");
		String address = req.getParameter("address");
		String phoneNumber = req.getParameter("phoneNumber");
		String role = req.getParameter("role");
		
		User user=new User();
		
		user.setAddress(address);
		user.setPassword(password);
		user.setEmail(email);
		user.setPhoneNumber(phoneNumber);
		user.setUserName(userName);
		user.setRole(role);
		UserDAOImpl userDAOImpl = new UserDAOImpl();
		int res = userDAOImpl.addUser(user);
		if(res==1)
		{
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			rd.forward(req, resp);
		}
		
		
		
	}

}
