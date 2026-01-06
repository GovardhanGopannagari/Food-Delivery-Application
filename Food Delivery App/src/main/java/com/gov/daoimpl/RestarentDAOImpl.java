package com.gov.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.gov.dao.RestarentDAO;
import com.gov.model.Restarent;
import com.gov.util.DBConnection;

public class RestarentDAOImpl implements RestarentDAO {

	
	public static final String INSERT_RESTARENT="insert into restarent(restarentId,restarentName,adimId,address,type,rating,ETA,imageUrl,isAvailable)"+
	"values(?,?,?,?,?,?,?,?,?)";
	
	
	public static final String GET_RESTARENT="select * from restarent where restarentId=?";
	
	public static final String Update_RESTARENT="update restarent set restarentName=?,adimId=?,rating=?,ETA=?,isAvailable=? where restarentId=? ";
	
	public static final String DELETE_RESTARENT="delete from restarent where restarentId=?";
	public static final String GET_ALL_RESTARENTS="select * from restarent";
	@Override
	public int addRestarent(Restarent restarent) {
		// TODO Auto-generated method stub
		
		int res=0;
		
		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(INSERT_RESTARENT);){
			pstmt.setInt(1, restarent.getRestarentId());
			pstmt.setString(2,restarent.getRestarentName());
			pstmt.setInt(3, restarent.getAdimId());
			pstmt.setString(4, restarent.getAddress());
			pstmt.setString(5, restarent.getType());
			pstmt.setInt(6, restarent.getRating());
			pstmt.setString(7, restarent.getETA());
			pstmt.setString(8, restarent.getImageUrl());
			pstmt.setString(9, restarent.getIsAvailable());
			res= pstmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
	}

	@Override
	public Restarent getRestarent(int restarentId) {
		// TODO Auto-generated method stub
		Restarent restarent=null;
		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(GET_RESTARENT);){
			
			pstmt.setInt(1, restarentId);
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				int id=res.getInt("restarentId");
				String name=res.getString("restarentName");
				int adminId=res.getInt("adimId");
				String address=res.getString("address");
				String type=res.getString("type");
				int rating=res.getInt("rating");
				String ETA=res.getString("ETA");
				String imageUrl=res.getString("imageUrl");
				String isAvailable=res.getString("isAvailable");
				restarent=new Restarent(id,name,adminId,address,type,rating,ETA,imageUrl,isAvailable);	
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return restarent;
	}

	@Override
	public void updateRestarent(Restarent restarent) {
		// TODO Auto-generated method stub

		
		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(Update_RESTARENT);){
			pstmt.setString(1,restarent.getRestarentName());
			pstmt.setInt(2, restarent.getAdimId());
			
			
			pstmt.setInt(3, restarent.getRating());
			pstmt.setString(4, restarent.getETA());
			
			pstmt.setString(5, restarent.getIsAvailable());
			pstmt.setInt(6, restarent.getRestarentId());
			int res = pstmt.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void deleteRestarent(int restarentId) {
		// TODO Auto-generated method stub
		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(DELETE_RESTARENT);){
			
			pstmt.setInt(1, restarentId);
			int res=pstmt.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public List<Restarent> getAllRestarent() {
		// TODO Auto-generated method stub
		List<Restarent> restarentList=new ArrayList<>();
		
		try (Connection con=DBConnection.getConnection();
				PreparedStatement pstmt = con.prepareStatement(GET_ALL_RESTARENTS);){
			
			ResultSet res = pstmt.executeQuery();
			
			while(res.next())
			{
				int id=res.getInt("restarentId");
				String name=res.getString("restarentName");
				int adminId=res.getInt("adimId");
				String address=res.getString("address");
				String type=res.getString("type");
				int rating=res.getInt("rating");
				String ETA=res.getString("ETA");
				String imageUrl=res.getString("imageUrl");
				String isAvailable=res.getString("isAvailable");
				Restarent restarent=new Restarent(id,name,adminId,address,type,rating,ETA,imageUrl,isAvailable);	
				restarentList.add(restarent);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return restarentList;
	}

}
