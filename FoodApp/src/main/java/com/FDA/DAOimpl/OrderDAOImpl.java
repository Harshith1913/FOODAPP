package com.FDA.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.FDA.DAO.OrderDAO;
import com.FDA.models.Order;
import com.util.DBconnection.DbConnection;

public class OrderDAOImpl implements OrderDAO {
	
	private static final String INSERT_ORDER;
	private static final String UPDATE_ORDER;
	private static final String GET_ORDER;
	private static final String GET_ALL_ORDER;
	private static final String DELETE_ORDER;
	
	
	static{
		INSERT_ORDER="insert into `orders`(`user_id`,`restaurant_id`,`total_amount`,`status`,`payment_mode` ,`delivery_address`) values(?,?,?,?,?,?)";
		UPDATE_ORDER= "update `orders` set `user_id` = ? ,`restaurant_id` = ? ,`total_amount`= ? ,`status` = ?,`payment_mode` = ?,`delivery_address`= ?  where `order_id` = ? " ;
		GET_ORDER = "Select * from `orders` where `order_id` = ? ";
		GET_ALL_ORDER = "Select * from `orders` ";
		DELETE_ORDER = "delete from `orders` where `order_id` = ?";
	}


	@Override
	public int addOrder(Order order) {
		int orderId=34;
		
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(INSERT_ORDER, Statement.RETURN_GENERATED_KEYS);

			pstmt.setInt(1, order.getUserId());
			pstmt.setInt(2, order.getRestaurantId());
			pstmt.setFloat(3, order.getTotalAmount());
			pstmt.setString(4, order.getStatus());
			pstmt.setString(5, order.getPaymentMode());
			pstmt.setString(6, order.getDeliveryAddress());
			
			int affectedRows = pstmt.executeUpdate();
			if(affectedRows == 0) {
				throw new SQLException("Create order failed, no rows affected");
			}
			
			try(ResultSet generatedKeys = pstmt.getGeneratedKeys()){
				if(generatedKeys.next()) {
					orderId = generatedKeys.getInt(1);
				}else {
					throw new SQLException("Create order failed, no ID affected.");
				}
				
			}
		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return orderId;
		
	}


	@Override
	public void updateOrder(Order order, int orderId) {
		
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(UPDATE_ORDER);

			pstmt.setInt(1, order.getUserId());
			pstmt.setInt(2, order.getRestaurantId());
			pstmt.setFloat(3, order.getTotalAmount());
			pstmt.setString(4, order.getStatus());
			pstmt.setString(5, order.getPaymentMode());
			pstmt.setString(6, order.getDeliveryAddress());
			pstmt.setInt(7, orderId);
			
			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}

		
	}


	@Override
	public void deleteOrder(int orderId) {
		
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(DELETE_ORDER);

			pstmt.setInt(1, orderId);
			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		
	}


	@Override
	public Order getOrder(int orderId) {
		Order order = null;

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(GET_ORDER);

			pstmt.setInt(1, orderId );
			ResultSet resultset=pstmt.executeQuery();

			if (resultset.next()) {  
	            order = extractOrder(resultset);
	        }

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return order;
	}


	@Override
	public List<Order> getAllOrders() {
		ArrayList<Order> list=new ArrayList<>();

		try(Connection con = DbConnection.getConnection();) {
			Statement stmt =con.createStatement();

			ResultSet resultset=stmt.executeQuery(GET_ALL_ORDER);
			while(resultset.next()) {
				list.add(extractOrder(resultset));
			}

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return list;
	}
	
	public Order extractOrder(ResultSet res) throws SQLException {

		Order order = null;
			int  order_id = res.getInt("order_id");
			int user_id = res.getInt("user_id");
			int restaurant_id = res.getInt("restaurant_id"); 
			int  total_amount= res.getInt("total_amount");
			String status = res.getString("status");
			String payment_mode = res.getString("payment_mode");
			String delivery_address = res.getString("delivery_address");

			order = new Order(order_id,user_id,restaurant_id,total_amount,status,payment_mode,delivery_address);

		
		return order;
	}
	
	

}
