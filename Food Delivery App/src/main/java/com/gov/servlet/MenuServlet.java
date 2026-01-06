package com.gov.servlet;

import java.io.IOException;
import java.util.List;

import com.gov.daoimpl.MenuDAOImpl;
import com.gov.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/menu")
public class MenuServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		
		
		int restarentId = Integer.parseInt(req.getParameter("restarentId").trim());
		
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		
		List<Menu> menuByRestarentId = menuDAOImpl.getMenuByRestarentId(restarentId);
		
	
		
		req.setAttribute("menuByRestarentId", menuByRestarentId);
		
		RequestDispatcher requestDispatcher = req.getRequestDispatcher("/menu.jsp");
		requestDispatcher.forward(req, resp);
		
	}
	
	

}
