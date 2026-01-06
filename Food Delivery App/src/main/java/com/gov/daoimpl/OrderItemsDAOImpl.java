package com.gov.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gov.dao.OrderItemsDAO;
import com.gov.model.OrderItems;
import com.gov.util.DBConnection;

public class OrderItemsDAOImpl implements OrderItemsDAO {

	public static final String INSERT_ORDERITEM="insert into orderitems(orderitemId,orderId,itemName,qty,totalPrice)values(?,?,?,?,?)";
	
	public static final String DELETE_ORDERITEM="delete from orderitems whrere orderitemId=?";
	
	public static final String GET_ALL_ORDERITEMS="select * from orderitems";
	@Override
	public int addOrderItems(OrderItems orderItems) {
		// TODO Auto-generated method stub
		
		
		int res=0;
		
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(INSERT_ORDERITEM);){
			pstmt.setInt(1, orderItems.getOrderitemId());
			pstmt.setInt(2, orderItems.getOrderId());
			pstmt.setString(3, orderItems.getItemName());
			pstmt.setInt(4, orderItems.getQty());
			pstmt.setInt(5, orderItems.getTotalPrice());
			
			res= pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public void deleteOrderItem(int orderitemId) {
		// TODO Auto-generated method stub
		
		
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(DELETE_ORDERITEM);){
			
			
			pstmt.setInt(1, orderitemId);
			int res = pstmt.executeUpdate();


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public List<OrderItems> getALLOrderItems() {
		// TODO Auto-generated method stub
		
		List<OrderItems> list=new ArrayList();
		
		
		try (Connection con= DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(GET_ALL_ORDERITEMS);){
			
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				int id=res.getInt("orderitemId");
				int orderId=res.getInt("orderId");
				String name=res.getString("itemName");
				int qty=res.getInt("qty");
				int totalPrice=res.getInt("totalPrice");
				OrderItems orderItem=new OrderItems(id,orderId,name,qty,totalPrice);
				list.add(orderItem);
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return list;

	}

}
