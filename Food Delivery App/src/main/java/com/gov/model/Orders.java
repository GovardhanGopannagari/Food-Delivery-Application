package com.gov.model;

public class Orders {
	
	
	private int orderId;
	private int userId;
	private int restarentId;
	private int totalAmont;
	private String orderDate;
	private String address;
	private String paymentMethod;
	private String status;
	public Orders(){
		
	}
	public Orders(int orderId, int userId, int restarentId, int totalAmont, String orderDate, String address,
			String paymentMethod, String status) {
		super();
		this.orderId = orderId;
		this.userId = userId;
		this.restarentId = restarentId;
		this.totalAmont = totalAmont;
		this.orderDate = orderDate;
		this.address = address;
		this.paymentMethod = paymentMethod;
		this.status = status;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getRestarentId() {
		return restarentId;
	}
	public void setRestarentId(int restarentId) {
		this.restarentId = restarentId;
	}
	public int getTotalAmont() {
		return totalAmont;
	}
	public void setTotalAmont(int totalAmont) {
		this.totalAmont = totalAmont;
	}
	public String getOrderDate() {
		return orderDate;
	}
	public void setOrderDate(String orderDate) {
		this.orderDate = orderDate;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPaymentMethod() {
		return paymentMethod;
	}
	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	@Override
	public String toString() {
		return "Orders [orderId=" + orderId + ", userId=" + userId + ", restarentId=" + restarentId + ", totalAmont="
				+ totalAmont + ", orderDate=" + orderDate + ", address=" + address + ", paymentMethod=" + paymentMethod
				+ ", status=" + status + "]";
	}
	

}
