<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List,com.FDA.models.Restaurants" %>
    
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <title>FoodExpress | Order Food Online</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <link rel="stylesheet" href="style.css">
  </head>
  <body>
    <!-- ===== NAVBAR ===== -->
    <nav class="navbar">
      <div class="logo">FoodExpress</div>

      <div class="nav-links">
        <a href="#">Home</a>
        <a href="cart.jsp">Cart</a>
        <a href="#">Profile</a>
      </div>

      <div class="nav-actions">
        <a href="login.html" class="login">Login</a>
        <a href="signup.html" class="signup">Sign Up</a>
      </div>
    </nav>

    <!-- ===== PAGE TITLE ===== -->
    <div class="page-title">Top Restaurants</div>

    <!-- ===== RESTAURANT LIST ===== -->
    <div class="restaurant-grid">
      <!-- Card 1 -->
      <%
      	List<Restaurants> allRestaurantsList = (List<Restaurants>)(request.getAttribute("allRestaurantsList"));
	      for(Restaurants restaurants : allRestaurantsList) {
      %>
      <a href="menu?restaurantId=<%= restaurants.getRestaurantId()%>">
	      <div class="restaurant-card">
	        <img
	          src="<%= restaurants.getImagePath() %>"
	          alt=""
	        />
	        <div class="card-content">
	          <div class="restaurant-name"><%= restaurants.getName() %></div>
	          <div class="cuisine"><%= restaurants.getCuisineType() %></div>
	          <div class="address"><%= restaurants.getAddress() %></div>
	          <div class="card-footer">
	            <span class="rating"><%= restaurants.getRating() %> ★</span>
	            <span class="delivery-time"><%= restaurants.getDeliveryTime() %> mins</span>
	          </div>
	        </div>
	      </div>
      </a>

      <%
      }
      %>
      </div>
  </body>
</html>

