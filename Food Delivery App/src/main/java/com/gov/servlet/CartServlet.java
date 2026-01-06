package com.gov.servlet;

import java.io.IOException;

import com.gov.daoimpl.MenuDAOImpl;
import com.gov.model.Cart;
import com.gov.model.CartItem;
import com.gov.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/cart")
public class CartServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		
		Cart cart = (Cart)session.getAttribute("cart");
		
	
		Integer oldRestarentId = (Integer)session.getAttribute("oldRestarentId");
//		
		int restarentId = Integer.parseInt(req.getParameter("restarentId"));
//		
		if(cart==null || oldRestarentId!=restarentId)
		{
			cart=new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("oldRestarentId", restarentId);
			
		}
		
		String action = req.getParameter("action");
		
		if(action.equals("add"))
		{
			
			addItemsIntoCart(req,cart);
		}
		else if(action.equals("update"))
		{
			updateItemOfCart(req,cart);
			
		}
		else if(action.equals("remove"))
		{
			deleteItemFromCart(req,cart);
		}
		resp.sendRedirect("cart.jsp");
	
	}

	public void deleteItemFromCart(HttpServletRequest req, Cart cart) {
		// TODO Auto-generated method stub
		int itemId = Integer.parseInt( req.getParameter("itemId"));
		cart.removeItem(itemId);
		
		
	}

	public void updateItemOfCart(HttpServletRequest req, Cart cart) {
		int itemId = Integer.parseInt( req.getParameter("itemId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		cart.updateItem(itemId, quantity);
	
		
	}

	public void addItemsIntoCart(HttpServletRequest req, Cart cart) {
		int itemId = Integer.parseInt( req.getParameter("itemId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		Menu menu = menuDAOImpl.getMenu(itemId);
		String img=menu.getImageUrl();
		int price = menu.getPrice();
		String itemName = menu.getItemName();
		CartItem cartItem = new CartItem(itemId,itemName,quantity,price,img);
		cart.addItem(cartItem);
		
		

		
	}
	
	
	

}
