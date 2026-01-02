package com.FDA.DAO;

import java.util.List;

import com.FDA.models.Restaurants;

public interface RestaurantsDAO {
	
	void addRestaurant(Restaurants restaurant );
	void updateRestaurant(Restaurants restaurant ,int restaurantId );
	void deleteRestaurant(int restaurantsId);
	Restaurants getRestaurant(int restaurantsId);
	List<Restaurants> getAllRestaurants();

}
