package com.servlet;

import java.io.IOException;
import java.util.List;

import com.FDA.DAOimpl.MenuDAOImpl;
import com.FDA.models.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet{

	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		System.out.println("menuservlet is called");
		
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		MenuDAOImpl menuDaoImpl=new MenuDAOImpl();
		List<Menu> getAllMenuBYRestaurantId=menuDaoImpl.getAllMenuBYRestaurantId(restaurantId);
	
//		for(Menu menu : getAllMenuBYRestaurantId) {
//			System.out.println(menu);
//		}
		
		req.setAttribute("getAllMenuBYRestaurantId", getAllMenuBYRestaurantId);
		RequestDispatcher rd=req.getRequestDispatcher("menus.jsp");
		rd.forward(req, resp);
	}
}
