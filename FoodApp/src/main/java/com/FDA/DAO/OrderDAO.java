package com.FDA.DAO;

import java.util.List;

import com.FDA.models.Order;

public interface OrderDAO {
	
	int addOrder(Order order);
	void updateOrder(Order order,int orderId);
	void deleteOrder(int orderId);
	Order getOrder(int orderId);
	List<Order> getAllOrders();


}
