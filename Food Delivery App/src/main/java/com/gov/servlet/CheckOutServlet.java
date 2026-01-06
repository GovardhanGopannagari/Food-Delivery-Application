package com.gov.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.gov.daoimpl.MenuDAOImpl;
import com.gov.daoimpl.OrderItemsDAOImpl;
import com.gov.daoimpl.OrdersDAOImpl;
import com.gov.model.Cart;
import com.gov.model.CartItem;
import com.gov.model.Menu;
import com.gov.model.OrderItems;
import com.gov.model.Orders;
import com.gov.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/checkout")
public class CheckOutServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("cart");
		
		User user =(User)session.getAttribute("user");
		int restarentId = (Integer)session.getAttribute("oldRestarentId");
		if(user==null)
		{
			RequestDispatcher rd = req.getRequestDispatcher("login.html");
			rd.forward(req, resp);
			
		}
		if(cart!=null && user!=null &&  !cart.getItems().isEmpty())
		{
			Orders order = new Orders();
			order.setUserId(user.getUserId());
			order.setRestarentId(restarentId);
			order.setOrderDate(""+new Timestamp(System.currentTimeMillis()));
			order.setAddress(req.getParameter("address"));
			order.setStatus("pending");
			order.setPaymentMethod(req.getParameter("payment method"));
			
			int totalAmonut=0;
			for(CartItem item:cart.getItems().values())
			{
				totalAmonut=totalAmonut+item.getPrice()*item.getPrice();
			}
			order.setTotalAmont(totalAmonut);
			OrdersDAOImpl ordersDAOImpl = new OrdersDAOImpl();
			int orderId = ordersDAOImpl.addOrder(order);
			for(CartItem item:cart.getItems().values())
			{
				int itemId=item.getItemId();
				int quantity = item.getQuantity();
				int totalPrice = cart.getTotalPrice();
				OrderItems orderItem = new OrderItems();
				orderItem.setOrderId(orderId);
				orderItem.setOrderitemId(itemId);
				MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
				Menu menu = menuDAOImpl.getMenu(itemId);
				
				orderItem.setItemName(menu.getItemName());
				orderItem.setQty(quantity);
				orderItem.setTotalPrice(totalPrice);
				
				OrderItemsDAOImpl orderItemsDAOImpl = new OrderItemsDAOImpl();
				orderItemsDAOImpl.addOrderItems(orderItem);
				
			}
			
			session.removeAttribute("cart");
			session.removeAttribute("oldRestarentId");
			
			resp.sendRedirect("OrderConfirmed.jsp");
		}
		
		else 
		{
			resp.sendRedirect("cart.jsp");
		}
		
	}
	
	

}
