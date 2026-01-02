package com.FDA.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.FDA.DAO.RestaurantsDAO;
import com.FDA.models.Restaurants;
import com.util.DBconnection.DbConnection;

public class RestaurantsDAOImpl implements RestaurantsDAO {

	private static final String INSERT_RESTAURANTS;
	private static final String UPDATE_RESTAURANTS;
	private static final String GET_RESTAURANTS_BY_ID;
	private static final String GET_ALL_RESTAURANTS;
	private static final String DELETE_RESTAURANTS;

	static {
		INSERT_RESTAURANTS = "insert into `restaurants`(`name`,`cuisine_type`,`delivery_time`,`address`,`admin_user_id`,`rating`,`is_active`,`image_path`)values(?,?,?,?,?,?,?,?)";
		UPDATE_RESTAURANTS ="update `restaurants` set `name` = ? ,`cuisine_type` = ?,`delivery_time`=?,`address`,`admin_user_id`=?,`rating`=?,`is_active`=?,`image_path`=? where `restaurant_id` = ?  ";
		GET_RESTAURANTS_BY_ID="select * from `restaurants` where `restaurant_id` = ? ";
		GET_ALL_RESTAURANTS="select * from `restaurants`";
		DELETE_RESTAURANTS ="delete from `restaurants` where `restaurant_id` = ?  ";
	}
	
	@Override
	public void addRestaurant(Restaurants restaurant) {
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(INSERT_RESTAURANTS);

			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCuisineType());
			pstmt.setInt(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setInt(5, restaurant.getAdminUserId());
			pstmt.setDouble(6, restaurant.getRating());
			pstmt.setBoolean(7, restaurant.getIsActive());
			pstmt.setString(8, restaurant.getImagePath());

			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		
	}

	@Override
	public void updateRestaurant(Restaurants restaurant,int restaurantsId) {
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(UPDATE_RESTAURANTS);

			pstmt.setString(1, restaurant.getName());
			pstmt.setString(2, restaurant.getCuisineType());
			pstmt.setInt(3, restaurant.getDeliveryTime());
			pstmt.setString(4, restaurant.getAddress());
			pstmt.setInt(5, restaurant.getAdminUserId());
			pstmt.setDouble(6, restaurant.getRating());
			pstmt.setBoolean(7, restaurant.getIsActive());
			pstmt.setString(8, restaurant.getImagePath());
			pstmt.setInt(9,restaurantsId);


			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		
	}

	@Override
	public void deleteRestaurant(int restaurantsId) {
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(DELETE_RESTAURANTS);

			pstmt.setInt(1, restaurantsId);
			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		
	}

	@Override
	public Restaurants getRestaurant(int restaurantsId) {
		Restaurants restaurant= null;

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(GET_RESTAURANTS_BY_ID);

			pstmt.setInt(1, restaurantsId );
			ResultSet resultset=pstmt.executeQuery();

			if(resultset.next())
				restaurant = extractRestaurant(resultset);

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return restaurant;
	}

	@Override
	public List<Restaurants> getAllRestaurants() {
		
		List<Restaurants> list=new ArrayList<>();

		try(Connection con = DbConnection.getConnection();) {
			Statement stmt =con.createStatement();

			ResultSet resultset=stmt.executeQuery(GET_ALL_RESTAURANTS);
			while(resultset.next()) {
				list.add(extractRestaurant(resultset));
			}

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return list;
	}
	
	
	 Restaurants extractRestaurant(ResultSet resultSet)throws SQLException {
		
		 	Restaurants restaurant =null;
		 	int restaurantId = resultSet.getInt("restaurant_id");
			String name= resultSet.getString("name");
			String cuisineType= resultSet.getString("cuisine_type");
			int deliveryTime= resultSet.getInt("delivery_time");
			String address = resultSet.getString("address");
			int adminUserId= resultSet.getInt("admin_user_id");
			float rating= resultSet.getInt("rating");
			boolean isActive= resultSet.getBoolean("is_active");
			String imagePath= resultSet.getString("image_path");
			
			restaurant =new  Restaurants(restaurantId,name,cuisineType,deliveryTime,address,adminUserId,rating,isActive,imagePath);
			return restaurant;
		
	}
	
	 
}
