package com.gov.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gov.dao.OrdersDAO;
import com.gov.model.Orders;
import com.gov.util.DBConnection;

public class OrdersDAOImpl implements OrdersDAO {
	
	
	public static final String INSERT_ORDER="insert into orders(orderId,userId,restarentId,totalAmont,orderDate,address,paymentMethod,status)"+
	"values(?,?,?,?,?,?,?,?)";
	
	
	public static final String GET_ORDER="Select * from orders where orderId=?";
	
	public static final String UPDATE_ORDER="update orders set totalAmont=?,paymentMethod=?,status=? where orderId=?";
	
	
	public static final String DELETE_ORDER="delete from orders where orderId=?";
	
	public static final String GET_ALL_ORDERS="select * from orders";

	@Override
	public int addOrder(Orders order) {
		// TODO Auto-generated method stub
		
		int res=0,orderId=0;
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(INSERT_ORDER);){
			
			pstmt.setInt(1,order.getOrderId());
			pstmt.setInt(2,order.getUserId());
			pstmt.setInt(3,order.getRestarentId());
			pstmt.setInt(4,order.getTotalAmont());
			pstmt.setString(5, order.getOrderDate());
			pstmt.setString(6,order.getAddress());
			pstmt.setString(7, order.getPaymentMethod());
			pstmt.setString(8, order.getStatus());
			res= pstmt.executeUpdate();
			if(res==0)
			{
				throw new SQLException("Creating order failed");
			}
			ResultSet generatedKeys = pstmt.getGeneratedKeys();
			if(generatedKeys.next())
			{
				orderId=generatedKeys.getInt(1);	
			}
			else {
				throw new SQLException("Creationg order failed, no ID obtained.");
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderId;
	}

	@Override
	public Orders getOrder(int orderId) {
		// TODO Auto-generated method stub
		
		Orders order=null;
		
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(GET_ORDER);){
			pstmt.setInt(1, orderId);
			ResultSet res = pstmt.executeQuery();
			
			
			while(res.next())
			{
				int oId=res.getInt("orderId");
				int userId=res.getInt("userId");
				int restId=res.getInt("restarentId");
				int totalAmount=res.getInt("totalAmont");
				String orderDate=res.getString("orderDate");
				String address=res.getString("address");
				String paymentMethod=res.getString("paymentMethod");
				String status=res.getString("status");
				
				order=new Orders(oId,userId,restId,totalAmount,orderDate,address,paymentMethod,status);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return order;
	}

	@Override
	public void updateOrders(Orders order) {
		// TODO Auto-generated method stub
		
		//totalAmout=?,paymentMethod=?,status=? where orderId=?
		try(Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(UPDATE_ORDER);) {
			
			
			pstmt.setInt(1,order.getTotalAmont());
			pstmt.setString(2, order.getPaymentMethod());
			pstmt.setString(3, order.getStatus());
			pstmt.setInt(4,order.getOrderId());
			int res= pstmt.executeUpdate();
			
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void deleteOrder(int orderId) {
		// TODO Auto-generated method stub
		
		
		try(Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(DELETE_ORDER);) {
			
			pstmt.setInt(1, orderId);
			int res = pstmt.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public List<Orders> gelAllOrders() {
		// TODO Auto-generated method stub
		
		List<Orders>list=new ArrayList();
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(GET_ALL_ORDERS);){
			ResultSet res = pstmt.executeQuery();
			
			
			while(res.next())
			{
				int oId=res.getInt("orderId");
				int userId=res.getInt("userId");
				int restId=res.getInt("restarentId");
				int totalAmount=res.getInt("totalAmont");
				String orderDate=res.getString("orderDate");
				String address=res.getString("address");
				String paymentMethod=res.getString("paymentMethod");
				String status=res.getString("status");
				
				Orders order=new Orders(oId,userId,restId,totalAmount,orderDate,address,paymentMethod,status);
				list.add(order);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return list;
	}

}
