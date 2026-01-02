package com.FDA.DAO;

import java.util.List;

import com.FDA.models.Menu;


public interface MenuDAO {
	
	void addMenu(Menu menu);
	void updateMenu(Menu menu,int menuId);
	void deleteMenu(int menuId);
	Menu getMenu(int menuId);
	List<Menu> getAllMenuBYRestaurantId(int restaurantsId);
	List<Menu> getAllMenu();

}
