package com.FDA.DAO;

import java.util.List;

import com.FDA.models.User;

public interface UserDAO {
	
	void addUser(User user);
	void updateUser(User user);
	void deleteUser(String email);
	User getUser(String email);
	List<User> getAllUsers();
	void insertUserDetials(User u);
	boolean checkDB(String email);
	String getPassword(String email);
	

}
