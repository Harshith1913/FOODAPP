package com.FDA.models;

public class Order {
	
	private int orderId;
	private int userId;
	private int restaurantId;
	private float totalAmount;
	private String status;
	private String paymentMode;
	private String deliveryAddress;
	
	public Order() {
		
	}

	public Order(int orderId,int userId, int restaurantId, float totalAmount, String status, String paymentMode,String deliveryAddress) {
		super();
		this.userId = userId;
		this.restaurantId = restaurantId;
		this.totalAmount = totalAmount;
		this.status = status;
		this.paymentMode = paymentMode;
		this.deliveryAddress = deliveryAddress;
	}
	

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public float getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(float totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentMode() {
		return paymentMode;
	}

	public void setPaymentMode(String paymentMode) {
		this.paymentMode = paymentMode;
	}

	public void setDeliveryAddress(String deliveryAddress) {
		this.deliveryAddress = deliveryAddress;
	}
	
	

	public String getDeliveryAddress() {
		return deliveryAddress;
	}

	@Override
	public String toString() {
		return "Order [userId=" + userId + ", restaurantId=" + restaurantId + ", totalAmount=" + totalAmount
				+ ", status=" + status + ", paymentMode=" + paymentMode + ", deliveryAddress=" + deliveryAddress + "]";
	}

	
	
	
	
	
}
