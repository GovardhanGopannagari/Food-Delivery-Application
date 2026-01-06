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
import jakarta.servlet.http.HttpSession;
@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
		

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        UserDAOImpl userDAOImpl = new UserDAOImpl();
        User user = userDAOImpl.getUser(email);

        if (user != null && password.equals(user.getPassword())) {
        	
        	HttpSession session = req.getSession();
        	
        	session.setAttribute("user", user);
        	resp.sendRedirect("cart.jsp");
        } else {
            req.setAttribute("error", "Invalid Email or Password");
            RequestDispatcher rd = req.getRequestDispatcher("login.html");
            rd.forward(req, resp);
        }
    }

}
