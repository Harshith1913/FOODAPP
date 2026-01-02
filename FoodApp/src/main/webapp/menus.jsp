<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List,com.FDA.models.Menu"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<title>Menu | FoodExpress</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0" />

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
}

body {
	background-color: #1d1c1c;
	color: #333;
}

/* ===== HEADER ===== */
.header {
	background-color: #111;
	color: #fff;
	padding: 20px;
	text-align: center;
	font-size: 26px;
	font-weight: bold;
}

/* ===== MENU GRID ===== */
.menu-container {
	max-width: 1200px;
	margin: 30px auto;
	padding: 0 20px;
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
	gap: 25px;
}

/* ===== MENU CARD ===== */
.menu-card {
	background-color: #fff;
	border-radius: 16px;
	overflow: hidden;
	box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
	transition: transform 0.3s ease, box-shadow 0.3s ease;
}

.menu-card:hover {
	transform: translateY(-6px);
	box-shadow: 0 14px 30px rgba(0, 0, 0, 0.15);
}

.menu-card img {
	width: 100%;
	height: 180px;
	object-fit: cover;
}

.menu-content {
	padding: 15px;
}

.item-name {
	font-size: 18px;
	font-weight: bold;
	margin-bottom: 6px;
}

.description {
	font-size: 14px;
	color: #666;
	line-height: 1.4;
	margin-bottom: 12px;
}

.menu-footer {
	display: flex;
	justify-content: space-between;
	align-items: center;
}

.price {
	font-size: 16px;
	font-weight: bold;
	color: #ff3b3b;
}

.add-cart-btn {
	background-color: #ff3b3b;
	color: white;
	border: none;
	padding: 8px 14px;
	border-radius: 20px;
	font-size: 14px;
	cursor: pointer;
	transition: background-color 0.3s ease;
}

.add-cart-btn:hover {
	background-color: #e60000;
}

/* ===== RESPONSIVE ===== */
@media ( max-width : 600px) {
	.header {
		font-size: 22px;
	}
}
</style>
</head>

<body>
	<!-- ===== HEADER ===== -->
	<div class="header">Restaurant Menu</div>

	<!-- ===== MENU ITEMS ===== -->
	<div class="menu-container">

		<%
    List<Menu> getAllMenuBYRestaurantId = (List<Menu>)request.getAttribute("getAllMenuBYRestaurantId");
    
    for(Menu menu : getAllMenuBYRestaurantId) {

    %>
		<!-- Menu 1 -->
		<div class="menu-card">
			<img src="<%= menu.getImagePath() %>" alt="<%= menu.getItemName() %>" />
			<div class="menu-content">
				<div class="item-name"><%= menu.getItemName() %></div>
				<div class="description">
					<%= menu.getDescription() %>
				</div>
				<div class="menu-footer">
					<span class="price">₹<%= menu.getPrice() %></span>

					<form action="cart">
						<input type="hidden" name="itemId" value="<%= menu.getMenuId() %>">
						<input type="hidden" name="restaurantId"
							value="<%= menu.getRestaurantId() %>"> <input
							type="hidden" name="imagePath" value="<%=menu.getImagePath()%>">
						<input type="hidden" name="quantity" value="1"> <input
							type="hidden" name="action" value="add"> <input
							type="submit" value="ADD TO CART"
							style="background-color: #ff3b3b; color: #ffffff; border: none; padding: 12px 20px; border-radius: 25px; font-size: 14px; font-weight: 600; cursor: pointer;"
							onmouseover="this.style.backgroundColor='#e60000'"
							onmouseout="this.style.backgroundColor='#ff3b3b'">

					</form>
				</div>
			</div>
		</div>
		<%
    }
      %>

	</div>
</body>
</html>
