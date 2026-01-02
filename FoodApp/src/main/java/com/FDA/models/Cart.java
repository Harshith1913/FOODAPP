package com.FDA.models;

import java.util.HashMap;
import java.util.Map;

public class Cart {
	
	private Map<Integer,CartItems> items;

	public Cart() {
		this.items = new HashMap<>();
	}
	
	public void addItem(CartItems item) {
		int itemId= item.getItemId();
		if(items.containsKey(itemId)) {
			
			CartItems existingItem = items.get(itemId);
			int newQua = item.getQuantity();
			int oldQua = existingItem.getQuantity();
			int sumQue = newQua+ oldQua;
			existingItem.setQuantity(sumQue);
		}
		else {
			items.put(itemId, item);
		}
		
	}
	
	public void updateItem(int itemId,int quantity) {
		
		if(items.containsKey(itemId)) {
			if(quantity <=0) {
				items.remove(itemId);
			}else {
				CartItems existingcartItem = items.get(itemId);
				existingcartItem.setQuantity(quantity);
			}
		}
		
	}
	
	public void removeItem(int itemId) {
		items.remove(itemId);
		
	}
	
	public Map<Integer,CartItems> getItems(){
		return items;
	}
	
	public double getTotalPrice() {
		double totalPrice = 0.0;
		for(CartItems item : items.values()) {
			totalPrice += item.getPrice() * item.getQuantity(); 
			
		}
		return totalPrice;
	}
	

}
