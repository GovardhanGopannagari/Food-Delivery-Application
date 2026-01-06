package com.gov.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gov.dao.MenuDAO;
import com.gov.model.Menu;
import com.gov.util.DBConnection;

public class MenuDAOImpl implements MenuDAO {
	
	
	
	public static final String INSERT_MENU="insert into menu(menuId,restarentId,itemName,description,price,rating,imageUrl,type,isAvailable)"+
	"values(?,?,?,?,?,?,?,?,?)";
	
	public static final String GET_MENU="select * from menu where menuId=?";
	
	public static final String GET_MENU_RESTARENTID="select * from menu where restarentId=?";
	
	public static final String UPDATE_MENU="update menu set itemName=?,description=?,price=?,rating=?,isAvailable=? where menuId=?";
	
	public static final String DELETE_MENU="delete from menu where menuId=?";
	
	public static final String GET_ALL_MENU="select * from menu";

	@Override
	public int addMenu(Menu menu) {
		// TODO Auto-generated method stub
		int res=0;
		
		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(INSERT_MENU);){
			
			pstmt.setInt(1, menu.getMenuId());
			pstmt.setInt(2, menu.getRestarentId());
			pstmt.setString(3, menu.getItemName());
			pstmt.setString(4, menu.getDescription());
			pstmt.setInt(5, menu.getPrice());
			pstmt.setInt(6, menu.getRating());
			pstmt.setString(7, menu.getImageUrl());
			pstmt.setString(8,menu.getType());
			pstmt.setString(9,menu.getIsAvailable());
			res = pstmt.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public Menu getMenu(int menuId) {
		// TODO Auto-generated method stub
		Menu menu=null;
		
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(GET_MENU);) {
			pstmt.setInt(1, menuId);
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				int mId=res.getInt("menuId");
				int restarentId=res.getInt("restarentId");
				String name=res.getString("itemName");
				String des=res.getString("description");
				int price=res.getInt("price");
				int rating=res.getInt("rating");
				String img=res.getString("imageUrl");
				String type=res.getString("type");
				String avai=res.getString("isAvailable");
				menu=new Menu(mId,restarentId,name,des,price,rating,img,type,avai);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return menu;
	}
	@Override
	public List<Menu> getMenuByRestarentId(int restarentId) {
		// TODO Auto-generated method stub
		List<Menu> list=new ArrayList<>();
		
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(GET_MENU_RESTARENTID);) {
			pstmt.setInt(1, restarentId);
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				int mId=res.getInt("menuId");
				int restaId=res.getInt("restarentId");
				String name=res.getString("itemName");
				String des=res.getString("description");
				int price=res.getInt("price");
				int rating=res.getInt("rating");
				String img=res.getString("imageUrl");
				String type=res.getString("type");
				String avai=res.getString("isAvailable");
				Menu menu=new Menu(mId,restaId,name,des,price,rating,img,type,avai);
				
				list.add(menu);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return list;
	}
	

	@Override
	public void updateMenu(Menu menu) {
		// TODO Auto-generated method stub

		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(UPDATE_MENU);){
			
			pstmt.setString(1, menu.getItemName());
			pstmt.setString(2, menu.getDescription());
			pstmt.setInt(3, menu.getPrice());
			pstmt.setInt(4, menu.getRating());
			pstmt.setString(5,menu.getIsAvailable());
			pstmt.setInt(6, menu.getMenuId());
			int res = pstmt.executeUpdate();


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void deleteMenu(int menuId) {
		// TODO Auto-generated method stub
		
		
		try (Connection con = DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(DELETE_MENU);){
			pstmt.setInt(1, menuId);
			int res = pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public List<Menu> getAllMenu() {
		// TODO Auto-generated method stub
		
		List<Menu>menuList=new ArrayList();
		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(GET_ALL_MENU);) {
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				int mId=res.getInt("menuId");
				int restarentId=res.getInt("restarentId");
				String name=res.getString("itemName");
				String des=res.getString("description");
				int price=res.getInt("price");
				int rating=res.getInt("rating");
				String img=res.getString("imageUrl");
				String type=res.getString("type");
				String avai=res.getString("isAvailable");
				Menu menu=new Menu(mId,restarentId,name,des,price,rating,img,type,avai);
				menuList.add(menu);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return menuList;
	}

}
