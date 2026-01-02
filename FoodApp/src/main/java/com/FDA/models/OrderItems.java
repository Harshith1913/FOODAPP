package com.FDA.models;

public class OrderItems {
	
	private int  orderId;
	private int  menuId;
	private float  totalAmount;
	
	
	
	public OrderItems() {
		
	}



	public OrderItems(int orderId, int menuId, float totalAmount) {
		super();
		this.orderId = orderId;
		this.menuId = menuId;
		this.totalAmount = totalAmount;
	}



	public int getOrderId() {
		return orderId;
	}



	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}



	public int getMenuId() {
		return menuId;
	}



	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}



	public float getTotalAmount() {
		return totalAmount;
	}



	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
	}



	@Override
	public String toString() {
		return "OrderItems [orderId=" + orderId + ", menuId=" + menuId + ", totalAmount=" + totalAmount + "]";
	}
	
	
	
	
	

}
