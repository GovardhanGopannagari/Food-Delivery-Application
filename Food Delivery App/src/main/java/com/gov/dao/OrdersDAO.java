package com.gov.dao;

import java.util.List;

import com.gov.model.Orders;

public interface OrdersDAO {
	
	int addOrder(Orders order);
	Orders getOrder(int orderId);
	void updateOrders(Orders order);
	void deleteOrder(int orderId);
	List<Orders> gelAllOrders();
	
	

}
