package com.servlet;


import java.io.IOException;

import com.FDA.DAOimpl.MenuDAOImpl;
import com.FDA.models.Cart;
import com.FDA.models.CartItems;
import com.FDA.models.Menu;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		Cart cart=(Cart)session.getAttribute("cart");
		Integer oldRestaurantId = (Integer)session.getAttribute("oldRestaurantId");
		
		int restaurantId = Integer.parseInt(req.getParameter("restaurantId"));
		
		if(cart == null || oldRestaurantId  != restaurantId) {
			
			cart = new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("oldRestaurantId", restaurantId);
		}
		
		 String action= req.getParameter("action");
		// session.setAttribute("imagePath", req.getParameter("imagePath"));
		 
		 switch (action){
		 	case "add":
		 		addItemToCart(req,cart);
		 		break;
		 	case "update":
		 		updateItemOfCart(req,cart);
		 		break;
		 	case "delete":
		 		deleteItemFromCart(req,cart);
		 		break;
	}
	RequestDispatcher rd=req.getRequestDispatcher("cart.jsp");
	rd.forward(req, resp);
		 
		 
		
	}

	private void addItemToCart(HttpServletRequest req, Cart cart) {
		int itemId= Integer.parseInt(req.getParameter("itemId"));
		int quantity= Integer.parseInt(req.getParameter("quantity"));
		
		MenuDAOImpl menuDaoImpl = new MenuDAOImpl();
		
		Menu menu = menuDaoImpl.getMenu(itemId);
		
		String itemName = menu.getItemName();
		float itemPrice = menu.getPrice();
		
		CartItems  cartItem=new CartItems(itemId, itemName, quantity, itemPrice);
		
		cart.addItem(cartItem);
		
		
		
	}
	

	private void updateItemOfCart(HttpServletRequest req, Cart cart) {
		int itemId = Integer.parseInt(req.getParameter("itemId"));
		int quantity = Integer.parseInt(req.getParameter("quantity" ));
		cart.updateItem(itemId, quantity);
		
	}

	private void deleteItemFromCart(HttpServletRequest req, Cart cart) {
		int itemId = Integer.parseInt(req.getParameter("itemId"));
		cart.removeItem(itemId);
		
	}

}
