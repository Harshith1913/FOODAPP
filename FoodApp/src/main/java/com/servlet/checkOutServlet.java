package com.servlet;

import java.io.IOException;

import com.FDA.DAOimpl.OrderDAOImpl;
import com.FDA.models.Cart;
import com.FDA.models.CartItems;
import com.FDA.models.Order;
import com.FDA.models.OrderItems;
import com.FDA.models.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class checkOutServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			 
		HttpSession session = req.getSession();
		Cart cart= (Cart)session.getAttribute("cart");
		User user = (User)session.getAttribute("user");
		int restaurantId= (Integer)session.getAttribute("oldRestaurantId");
		String address = req.getParameter("address");
		String paymentMethod = req.getParameter("paymentMethod"); 
		
		if(user == null) {
			 RequestDispatcher rd= req.getRequestDispatcher("login.html");
			rd.forward(req,resp);
		}
		if(cart != null && user != null && !cart.getItems().isEmpty()) {
			 Order order = new Order();
			 order.setUserId(user.getUserId());
			 order.setRestaurantId(restaurantId);
			 order.setDeliveryAddress(address);
			 order.setStatus("pending");
			 order.setPaymentMode(paymentMethod);
			 double totalAmount = 0.0;
			for(CartItems item : cart.getItems().values()) {
				totalAmount = totalAmount + item.getQuantity()* item.getPrice();
			}
			order.setTotalAmount((float)totalAmount);
			OrderDAOImpl orderDaoImpl = new OrderDAOImpl();
			int orderId=orderDaoImpl.addOrder(order);
			
			for(CartItems item : cart.getItems().values()) {

				int itemId = item.getItemId();
				int quantity = item.getQuantity();
				double totalPrice = totalAmount;
				
				OrderItems orderItem = new OrderItems();
				orderItem.setOrderId(orderId);
				orderItem.setMenuId(itemId);
				orderItem.setTotalAmount((float)totalPrice);
			}
			session.removeAttribute("cart");
			session.removeAttribute("oldRestaurantId");
			session.removeAttribute("user");
			req.setAttribute("orderId", orderId);
			req.setAttribute("paymentMethod", paymentMethod);
			req.setAttribute("totalAmount", totalAmount);
			
			RequestDispatcher rd =req.getRequestDispatcher("orderConfiramation.jsp");
			rd.forward(req, resp);
			
		}else {
			
			resp.sendRedirect("cart.jsp");
		}
		
	}

}
