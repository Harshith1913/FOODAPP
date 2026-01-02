package com.FDA.DAO;

import java.util.List;

import com.FDA.models.OrderItems;

public interface OrderItemsDAO {
	
	void addOrderItems(OrderItems orderItems);
	void updateOrderItems(OrderItems orderItems,int orderItemsId);
	void deleteOrderItems(int orderItemsId );
	OrderItems getOrderItems(int orderItemsId);
	List<OrderItems> getAllOrderItems();

}
