package com.gov.daoimpl;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.gov.dao.UserDAO;
import com.gov.model.User;
import com.gov.util.DBConnection;

public class UserDAOImpl implements UserDAO {

	public static final String INSERT_USER="insert into user(userId,userName,password,email,address,phoneNumber,role,lastLoignDate,CreatedDate)"+
			"values(?,?,?,?,?,?,?,?,?)";
	public static final String GET_USER="Select * from user where userId=?";
	public static final String GET_USER_BY_EMAIL="Select * from user where email=?";

	public static final String UPDATE_USER="update user set userName=?,password=?,email=?,address=?,phoneNumber=? where userId=?";


	public static final String DELETE_USER="delete from user where userId=?";
	public static final String GET_ALL_USERS="select * from user";
	@Override
	public int addUser(User user) {
		int res=0;

		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(INSERT_USER);) {

			pstmt.setInt(1, user.getUserId());
			pstmt.setString(2, user.getUserName());
			pstmt.setString(3, user.getPassword());
			pstmt.setString(4, user.getEmail());
			pstmt.setString(5,user.getAddress());
			pstmt.setString(6,user.getPhoneNumber());
			pstmt.setString(7, user.getRole());
			pstmt.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
			pstmt.setTimestamp(9, new Timestamp(System.currentTimeMillis()));
			res=pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return res;
	}

	@Override
	public User getUser(int userId) {
		// TODO Auto-generated method stub
		User user=null;

		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(GET_USER);){
			pstmt.setInt(1, userId);
			ResultSet res = pstmt.executeQuery();
			while(res.next())
			{
				int id=res.getInt("userId");
				String name=res.getString("userName");
				String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String phonumber=res.getString("phoneNumber");
				String role=res.getString("role");
				Timestamp lastLoginDate=res.getTimestamp("lastLoignDate");
				Timestamp createdDate=res.getTimestamp("CreatedDate");
				user=new User(id,name,password,email,address,phonumber,role,lastLoginDate,createdDate);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}



		return user;
	}
	
	//user details with email
	
	@Override
	public User getUser(String email) {
		User user=null;

		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(GET_USER_BY_EMAIL);){
			pstmt.setString(1, email);
			ResultSet res = pstmt.executeQuery();
			while(res.next())
			{
				int userId=res.getInt("userId");
				String name=res.getString("userName");
				String password=res.getString("password");

				String address=res.getString("address");
				String phonumber=res.getString("phoneNumber");
				String role=res.getString("role");
				Timestamp lastLoginDate=res.getTimestamp("lastLoignDate");
				Timestamp createdDate=res.getTimestamp("CreatedDate");
				user=new User(userId,name,password,email,address,phonumber,role,lastLoginDate,createdDate);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return user;
	}






	@Override
	public void updateUser(User user) {
		// TODO Auto-generated method stub



		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(UPDATE_USER);){

			pstmt.setString(1, user.getUserName());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5, user.getPhoneNumber());
			pstmt.setInt(6, user.getUserId());
			int res = pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}



	}

	@Override
	public void deleteuser(int userId) {
		// TODO Auto-generated method stub

		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(DELETE_USER);){

			pstmt.setInt(1, userId);
			int res = pstmt.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}








	}

	@Override
	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		List<User> listOfUsers=new ArrayList<>();

		try(Connection con=DBConnection.getConnection();
				PreparedStatement pstmt= con.prepareStatement(GET_ALL_USERS);) {
			ResultSet res = pstmt.executeQuery();
			while(res.next())
			{
				int id=res.getInt("userId");
				String name=res.getString("userName");
				String password=res.getString("password");
				String email=res.getString("email");
				String address=res.getString("address");
				String phonumber=res.getString("phoneNumber");
				String role=res.getString("role");
				Timestamp lastLoginDate=res.getTimestamp("lastLoignDate");
				Timestamp createdDate=res.getTimestamp("CreatedDate");
				User user=new User(id,name,password,email,address,phonumber,role,lastLoginDate,createdDate);

				listOfUsers.add(user);
			}


		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return listOfUsers;
	}

}
