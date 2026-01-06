package com.gov.dao;

import java.util.List;

import com.gov.model.OrderItems;

public interface OrderItemsDAO {
	
	int addOrderItems(OrderItems orderItems);
	void deleteOrderItem(int orderitemId);
	List<OrderItems> getALLOrderItems();

}
