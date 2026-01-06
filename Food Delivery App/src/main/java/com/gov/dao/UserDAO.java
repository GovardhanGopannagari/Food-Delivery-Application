package com.gov.dao;
import java.util.List;

import com.gov.model.User;
public interface UserDAO {

	int addUser(User user);
	User getUser(int userId);
	void updateUser(User user);
	void deleteuser(int userId);
	List<User> getAllUsers();
	
	User getUser(String email);
	
}
