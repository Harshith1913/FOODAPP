package com.FDA.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.FDA.DAO.MenuDAO;
import com.FDA.models.Menu;
import com.util.DBconnection.DbConnection;

public class MenuDAOImpl implements MenuDAO{

	private static final String INSERT_MENU;
	private static final String UPDATE_MENU;
	private static final String GET_MENU;
	private static final String GET_ALL_MENU;
	private static final String GET_ALL_MENU_BY_RESTAURANT_ID;
	private static final String DELETE_MENU;

	static{
		INSERT_MENU="insert into `menu`(`restaurant_id`,`item_name`,`description`,`price`,`is_available`,`image_path`) values(?,?,?,?,?,?)";
		UPDATE_MENU= "update `menu` set `restaurant_id`= ? ,`item_name`= ? ,`description`= ? ,`price`= ? ,`is_available`= ? ,`image_path`= ? where `menu_id` = ?  " ;
		GET_MENU = "Select * from `menu` where `menu_id` = ? ";
		GET_ALL_MENU = "Select * from `menu` ";
		GET_ALL_MENU_BY_RESTAURANT_ID = "Select * from `menu` where `restaurant_id`= ?";
		DELETE_MENU= "delete from `menu` where `menu_id` = ?";
		
	}

	@Override
	public void addMenu(Menu menu) {
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(INSERT_MENU);

			pstmt.setInt(1, menu.getRestaurantId());
			pstmt.setString(2, menu.getItemName());
			pstmt.setString(3, menu.getDescription());
			pstmt.setFloat(4, menu.getPrice());
			pstmt.setBoolean(5, menu.getIsAvailable());
			pstmt.setString(6, menu.getImagePath());

			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}

	}

	@Override
	public void updateMenu(Menu menu,int menuId) {

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(UPDATE_MENU);

			pstmt.setInt(1, menu.getRestaurantId());
			pstmt.setString(2, menu.getItemName());
			pstmt.setString(3, menu.getDescription());
			pstmt.setFloat(4, menu.getPrice());
			pstmt.setBoolean(5, menu.getIsAvailable());
			pstmt.setString(6, menu.getImagePath());
			pstmt.setInt(7, menuId);



			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}

	}

	@Override
	public void deleteMenu(int menuId) {
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(DELETE_MENU);

			pstmt.setInt(1, menuId);
			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}

	}

	@Override
	public Menu getMenu(int menuId) {
		Menu menu = null;

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(GET_MENU);

			pstmt.setInt(1, menuId );
			ResultSet resultset=pstmt.executeQuery();

			if (resultset.next()) {  
	            menu = extractMenu(resultset);
	        }

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return menu;
	}

	@Override
	public List<Menu> getAllMenu() {
		ArrayList<Menu> list=new ArrayList<>();

		try(Connection con = DbConnection.getConnection();) {
			Statement stmt =con.createStatement();

			ResultSet resultset= stmt.executeQuery(GET_ALL_MENU);
			while(resultset.next()) {
				list.add(extractMenu(resultset));
			}

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return list;
	}
	
	


	@Override
	public List<Menu> getAllMenuBYRestaurantId(int restaurantsId) {
		ArrayList<Menu> list=new ArrayList<>();

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(GET_ALL_MENU_BY_RESTAURANT_ID);

			pstmt.setInt(1, restaurantsId );
			ResultSet resultset=pstmt.executeQuery();
			while(resultset.next()) {
				list.add(extractMenu(resultset));
			}

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return list;
	}

	public Menu extractMenu(ResultSet resultSet) throws SQLException {
		Menu menu = null;
		int  menuId = resultSet.getInt("menu_id");
		int  restaurant_id= resultSet.getInt("restaurant_id");
		String item_name = resultSet.getString("item_name"); 
		String description = resultSet.getString("description");
		float price = resultSet.getFloat("price");
		boolean is_available = resultSet.getBoolean("is_available");
		String image_path = resultSet.getString("image_path");

		menu = new Menu(menuId,restaurant_id,item_name,description,price,is_available,image_path);

		return menu;




	}





}
