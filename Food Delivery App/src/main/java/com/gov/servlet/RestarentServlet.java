package com.gov.servlet;

import java.io.IOException;
import java.util.List;

import com.gov.daoimpl.RestarentDAOImpl;
import com.gov.model.Restarent;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/restarent")
public class RestarentServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
		RestarentDAOImpl restarentDAOImpl = new RestarentDAOImpl();
		
		List<Restarent> allRestarent = restarentDAOImpl.getAllRestarent();
		
		
		
		req.setAttribute("allRestarent", allRestarent);
		
		RequestDispatcher requestDispatcher = req.getRequestDispatcher("/Restarent.jsp");
		requestDispatcher.forward(req, resp);
		
		
	}
	

}
