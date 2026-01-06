package com.gov.model;

public class OrderItems {
	private int orderitemId;
	private int orderId;
	private String itemName;
	private int qty;
	private int totalPrice;
	public OrderItems() {
		
	}
	public OrderItems(int orderitemId, int orderId, String itemName, int qty, int totalPrice) {
		super();
		this.orderitemId = orderitemId;
		this.orderId = orderId;
		this.itemName = itemName;
		this.qty = qty;
		this.totalPrice = totalPrice;
	}
	public int getOrderitemId() {
		return orderitemId;
	}
	public void setOrderitemId(int orderitemId) {
		this.orderitemId = orderitemId;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public int getTotalPrice() {
		return totalPrice;
	}
	public void setTotalPrice(int totalPrice) {
		this.totalPrice = totalPrice;
	}
	@Override
	public String toString() {
		return "OrderItems [orderitemId=" + orderitemId + ", orderId=" + orderId + ", itemName=" + itemName + ", qty="
				+ qty + ", totalPrice=" + totalPrice + "]";
	}
	
	
}
