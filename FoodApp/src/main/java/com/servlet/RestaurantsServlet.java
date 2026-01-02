package com.servlet;

import java.io.IOException;
import java.util.List;

import com.FDA.DAOimpl.RestaurantsDAOImpl;
import com.FDA.models.Restaurants;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/restaurant")
public class RestaurantsServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		RestaurantsDAOImpl  restaurantsDAOImpl = new RestaurantsDAOImpl(); 
		List<Restaurants> allRestaurantsList = restaurantsDAOImpl.getAllRestaurants();
		for(Restaurants restaurants : allRestaurantsList) {
			//System.out.println(restaurants);
		}
		 HttpSession session = req.getSession();
		
		session.removeAttribute("cart");
	    session.removeAttribute("oldRestaurantId");

		
		
		req.setAttribute("allRestaurantsList", allRestaurantsList);
		
		RequestDispatcher rd=req.getRequestDispatcher("restaurants.jsp");
		rd.forward(req, resp);
		
	}

}
