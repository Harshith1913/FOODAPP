package com.FDA.DAOimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.FDA.DAO.OrderItemsDAO;
import com.FDA.models.OrderItems;
import com.util.DBconnection.DbConnection;

public class OrderItemsDAOImpl implements OrderItemsDAO {
	
	private static final String INSERT_ORDER_ITEMS;
	private static final String UPDATE_ORDER_ITEMS;
	private static final String GET_ORDER_ITEMS;
	private static final String GET_ALL_ORDER_ITEMS;
	private static final String DELETE_ORDER_ITEMS;
	
	
	static{
		INSERT_ORDER_ITEMS="insert into `order_items`(`order_id`,`menu_id`,`total_amount`) values(?,?,?)";
		UPDATE_ORDER_ITEMS= "update `order_items` set `order_id` = ?,`menu_id` = ?,`total_amount` = ? where  `order_id` = ?  " ;
		GET_ORDER_ITEMS = "Select * from `order_items` where `order_id` = ? ";
		GET_ALL_ORDER_ITEMS = "Select * from `order_items` ";
		DELETE_ORDER_ITEMS = "delete from `order_items` where `order_id` = ?";
	}


	@Override
	public void addOrderItems(OrderItems orderItems) {
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(INSERT_ORDER_ITEMS);

			pstmt.setInt(1, orderItems.getOrderId());
			pstmt.setInt(2, orderItems.getMenuId());
			pstmt.setFloat(3, orderItems.getTotalAmount());
			

			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}		
	}


	@Override
	public void updateOrderItems(OrderItems orderItems, int orderItemsId) {
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(UPDATE_ORDER_ITEMS);

			pstmt.setInt(1, orderItems.getOrderId());
			pstmt.setInt(2, orderItems.getMenuId());
			pstmt.setFloat(3, orderItems.getTotalAmount());
			pstmt.setInt(4, orderItemsId);
			
			

			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}	
		
	}


	@Override
	public void deleteOrderItems(int orderItemsId) {
		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(DELETE_ORDER_ITEMS);

			pstmt.setInt(1, orderItemsId);
			pstmt.executeUpdate();

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		
	}


	@Override
	public OrderItems getOrderItems(int orderItemsId) {
		OrderItems orderItems = null;

		try(Connection con = DbConnection.getConnection();) {
			PreparedStatement pstmt =con.prepareStatement(GET_ORDER_ITEMS);

			pstmt.setInt(1, orderItemsId );
			ResultSet resultset=pstmt.executeQuery();
			if(resultset.next())
				orderItems = extractOrderItems(resultset);

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return orderItems;
	}


	@Override
	public List<OrderItems> getAllOrderItems() {
		
		ArrayList<OrderItems> list=new ArrayList<>();

		try(Connection con = DbConnection.getConnection();) {
			Statement stmt =con.createStatement();

			ResultSet resultset=stmt.executeQuery(GET_ALL_ORDER_ITEMS);
			while(resultset.next()) {
				list.add(extractOrderItems(resultset));
			}

		} catch (SQLException sqe) {
			sqe.printStackTrace();
		}
		return list;
	}
	
	public OrderItems extractOrderItems(ResultSet res) throws SQLException {

		OrderItems orderItems = null;
		

			int order_id = res.getInt("order_id");
			int menu_id = res.getInt("menu_id"); 
			float total_amount = res.getFloat("total_amount");
			

			orderItems = new OrderItems(order_id,menu_id,total_amount);

		
		return orderItems;
	}
	
	
	
	
	
	
}
