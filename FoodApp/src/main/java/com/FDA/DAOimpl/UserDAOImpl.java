package com.FDA.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.FDA.DAO.UserDAO;
import com.FDA.models.User;
import com.util.DBconnection.DbConnection;


public class UserDAOImpl implements UserDAO {
	
	private static final String INSERT_USER_QUERY;
	private static final String UPDATE_USER;
	private static final String GET_USER;
	private static final String GET_ALL_USERS;
	private static final String DELETE_USER;
	
	
	static{
		INSERT_USER_QUERY="insert into `users`(`username`,`password`,`email`,`phone`,`address`,`role`) values(?,?,?,?,?,?)";
		UPDATE_USER= "update `users` set `username` = ?,`password` = ?,`phone` = ?,`address` = ?,`role` = ? where  `email` = ?  " ;
		GET_USER = "Select * from `users` where `email` = ? ";
		GET_ALL_USERS = "Select * from `users` ";
		DELETE_USER = "delete from `users` where `email` = ?";
	}

	@Override
	public void addUser(User user) {

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(INSERT_USER_QUERY);

			pstmt.setString(1, user.getUserName());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getEmail());
			pstmt.setString(4, user.getPhone());
			pstmt.setString(5, user.getAddress());
			pstmt.setString(6, user.getRole());

			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}

	}

	@Override
	public void updateUser(User user) {

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(UPDATE_USER);

			pstmt.setString(1, user.getUserName());
			pstmt.setString(2, user.getPassword());
			pstmt.setString(3, user.getPhone());
			pstmt.setString(4, user.getAddress());
			pstmt.setString(5, user.getRole());
			pstmt.setString(6, user.getEmail());


			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}


	}

	@Override
	public void deleteUser(String email) {

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(DELETE_USER);

			pstmt.setString(1, email);
			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}


	}

	@Override
	public User getUser(String email) {
		User user = null;

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(GET_USER);

			pstmt.setString(1, email );
			ResultSet resultset=pstmt.executeQuery();

			if(resultset.next())
				user = extractUser(resultset);
			
		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return user;

	}

	@Override
	public List<User> getAllUsers() {
		ArrayList<User> list=new ArrayList<>();

		try(Connection con = DbConnection.getConnection();) {
			Statement stmt =con.createStatement();

			ResultSet resultset=stmt.executeQuery(GET_ALL_USERS);
			while(resultset.next()) {
				list.add(extractUser(resultset));
			}

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return list;

	}


	public User extractUser(ResultSet res) throws SQLException {

		User user = null;
			int userId = res.getInt("user_id");
			String userName = res.getString("username");
			String password = res.getString("password"); 
			String email = res.getString("email");
			String phone = res.getString("phone");
			String address = res.getString("address");
			String role = res.getString("role");

			user = new User(userId,userName,password,email,phone,address,role);

		return user;
	}
	
	@Override
	public void insertUserDetials(User u) {
		String query="insert into `users`(`email`,`username`,`password`) values(?,?,?)";

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(query);

			pstmt.setString(1, u.getEmail());
			pstmt.setString(2, u.getUserName());
			pstmt.setString(3, u.getPassword());

			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			// TODO Auto-generated catch block
			sqe.printStackTrace();
		}

	}

	@Override
	public boolean checkDB(String checkemail) {

		String query="select `email` from `users` where `email`=?";
		Connection con = DbConnection.getConnection();
		try {
			PreparedStatement pstmt =con.prepareStatement(query);
			pstmt.setString(1,checkemail);
			ResultSet res=pstmt.executeQuery();
			if( res.next()) {
				return true;
			}

		}
		catch (SQLException sqe){
			sqe.printStackTrace();
		}

		return false;

	}

	@Override
	public String getPassword(String email) {
		String query="select `password` from `users` where `email`=?";

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(query);
			pstmt.setString(1,email);
			ResultSet res=pstmt.executeQuery();
			if( res.next()) {
				return res.getString("password");
			}

		}
		catch (SQLException sqe){
			sqe.printStackTrace();
		}

		return null;
	}


}
