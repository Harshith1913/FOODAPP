<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@page import="com.FDA.models.Cart,com.FDA.models.CartItems"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<title>My Cart | FoodExpress</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0" />

<style>
/* ===== CSS VARIABLES ===== */
:root {
	--bg-dark: #111010;
	--bg-card: #ffffff;
	--text-dark: #333333;
	--text-muted: #757575;
	--primary-red: #ff3b3b;
	--primary-red-hover: #e60000;
	--shadow-soft: 0 8px 20px rgba(0, 0, 0, 0.08);
	--radius-lg: 14px;
}

/* ===== GLOBAL RESET ===== */
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
}

body {
	background-color: var(--bg-dark);
	color: var(--text-dark);
	line-height: 1.5;
}

/* ===== HEADER ===== */
.header {
	background-color: #111;
	color: #ffffff;
	padding: 18px;
	text-align: center;
	font-size: 24px;
	font-weight: 700;
}

/* ===== CART CONTAINER ===== */
.cart-container {
	display: flex;
	gap: 25px;
	align-items: flex-start; /* keeps summary at top */
	flex-wrap: nowrap; /* prevents going down */
}

/* ===== CART ITEMS ===== */
.cart-items {
	flex: 2;
	background-color: var(--bg-card);
	border-radius: var(--radius-lg);
	padding: 20px;
	box-shadow: var(--shadow-soft);
}

.cart-title {
	font-size: 20px;
	font-weight: 700;
	margin-bottom: 20px;
}

/* ===== SINGLE CART ITEM ===== */
.cart-item {
	display: flex;
	gap: 15px;
	padding: 15px 0;
	border-bottom: 1px solid #eeeeee;
}

.cart-item:last-child {
	border-bottom: none;
}

.cart-item img {
	width: 90px;
	height: 80px;
	border-radius: 10px;
	object-fit: cover;
}

.item-details {
	flex: 1;
}

.item-name {
	font-size: 16px;
	font-weight: 600;
	margin-bottom: 6px;
}

.item-price {
	font-size: 14px;
	font-weight: 600;
	color: var(--primary-red);
	margin-bottom: 6px;
}

.quantity {
	font-size: 14px;
	color: #555555;
}

.remove-btn a {
	color: var(--primary-red);
	font-size: 14px;
	text-decoration: none;
	cursor: pointer;
}

.remove-btn a:hover {
	text-decoration: underline;
}

/* ===== CHECKOUT BUTTON ===== */
.checkout-btn {
	margin-top: 20px;
	width: 100%;
	padding: 12px;
	background-color: var(--primary-red);
	color: #ffffff;
	border: none;
	border-radius: 25px;
	font-size: 16px;
	font-weight: 600;
	cursor: pointer;
	transition: background-color 0.3s ease;
}

.checkout-btn:hover {
	background-color: var(--primary-red-hover);
}

/* ===== EMPTY CART SCREEN ===== */
.empty-cart-wrapper {
	min-height: calc(100vh - 80px);
	display: flex;
	flex-direction: column;
	justify-content: center;
	align-items: center;
	background-color: #111010;
}

.empty-cart-wrapper h2 {
	color: #ff6b6b;
	font-size: 28px;
	margin-bottom: 20px;
	font-weight: 600;
}

.empty-cart-box {
	background-color: #2b2b2b;
	padding: 35px 50px;
	border-radius: 14px;
	text-align: center;
	min-width: 420px;
	box-shadow: 0 10px 25px rgba(0, 0, 0, 0.4);
}

.empty-cart-box p {
	color: #d0d0d0;
	font-size: 16px;
	margin-bottom: 20px;
}

/* ===== OUTLINE BUTTON ===== */
.add-items-btn {
	display: inline-block;
	padding: 10px 26px;
	border: 2px solid #ff6b6b;
	color: #ff6b6b;
	text-decoration: none;
	border-radius: 8px;
	font-size: 14px;
	font-weight: 600;
	transition: all 0.3s ease;
}

.add-items-btn:hover {
	background-color: #ff6b6b;
	color: #111010;
}

/* ===== RESPONSIVE ===== */
@media ( max-width : 768px) {
	.cart-container {
		flex-direction: column;
	}
}

/* ===== CART ITEM LAYOUT ===== */
.cart-item {
	display: flex;
	align-items: center;
	gap: 16px;
	padding: 16px 0;
	border-bottom: 1px solid #eeeeee;
}

.cart-item:last-child {
	border-bottom: none;
}

/* ===== ITEM DETAILS ===== */
.item-details {
	flex: 1;
}

.item-name {
	font-size: 16px;
	font-weight: 600;
	color: #333;
	margin-bottom: 4px;
}

.item-price {
	font-size: 14px;
	font-weight: 600;
	color: #ff3b3b;
	margin-bottom: 4px;
}

.quantity {
	font-size: 13px;
	color: #666;
}

/* ===== QUANTITY CONTROLS ===== */
.quantity-controls {
	display: flex;
	align-items: center;
	gap: 10px;
}

.quantity-controls p {
	min-width: 22px;
	text-align: center;
	font-weight: 600;
	color: #333;
}

/* + / - BUTTONS */
.quantity-btn, .quentity-btm {
	width: 32px;
	height: 32px;
	border-radius: 50%;
	border: 1px solid #ddd;
	background-color: #ffffff;
	color: #333;
	font-size: 18px;
	font-weight: bold;
	cursor: pointer;
	line-height: 1;
	transition: all 0.2s ease;
}

.quantity-btn:hover, .quentity-btm:hover {
	background-color: #f2f2f2;
}

.quentity-btm:disabled {
	cursor: not-allowed;
	opacity: 0.5;
}

/* ===== REMOVE BUTTON ===== */
.remove-btn {
	margin-left: 10px;
}

.remove-btm {
	background: none;
	border: none;
	color: #ff3b3b;
	font-size: 14px;
	font-weight: 600;
	cursor: pointer;
	padding: 4px 6px;
}

.remove-btm:hover {
	text-decoration: underline;
}

/* ===== ADD MORE ITEMS ===== */
.add-more-items {
	text-align: center;
	margin: 30px 0 50px;
}

.add-more-items-btn {
	display: inline-block;
	padding: 12px 32px;
	border: 2px solid #ff3b3b;
	color: #ff3b3b;
	border-radius: 25px;
	text-decoration: none;
	font-size: 14px;
	font-weight: 600;
	transition: all 0.3s ease;
}

.add-more-items-btn:hover {
	background-color: #ff3b3b;
	color: #ffffff;
}

/* ===== MOBILE RESPONSIVE ===== */
@media ( max-width : 768px) {
	.cart-item {
		flex-direction: column;
		align-items: flex-start;
	}
	.quantity-controls {
		margin-top: 8px;
	}
	.remove-btn {
		margin-left: 0;
	}
}
/* ===== ORDER SUMMARY (RIGHT SIDE) ===== */
.summary {
	flex: 1;
	background-color: #ffffff;
	border-radius: 14px;
	padding: 20px;
	box-shadow: 0 8px 20px rgba(0, 0, 0, 0.08);
	height: fit-content;
	/* keeps it on right side */
	margin-left: auto;
}

/* TITLE */
.summary-title {
	font-size: 20px;
	font-weight: 700;
	margin-bottom: 20px;
	color: #333;
}

/* ROWS (LIKE TABLE) */
.summary-row {
	display: flex;
	justify-content: space-between;
	align-items: center;
	margin-bottom: 14px;
	font-size: 15px;
	color: #444;
}

/* TOTAL ROW */
.summary-row.total {
	margin-top: 12px;
	padding-top: 12px;
	border-top: 1px solid #eeeeee;
	font-size: 18px;
	font-weight: 700;
}

.summary-row.total span:last-child {
	color: #ff3b3b;
}

.summary {
	flex: 1;
}
</style>
</head>

<body>

	<!-- ===== HEADER ===== -->

	<%
Cart cart = (Cart) session.getAttribute("cart");
	Integer restaurantId= (Integer)session.getAttribute("oldRestaurantId");
%>

	<%-- ===== CART WITH ITEMS ===== --%>
	<%
if (cart != null && !cart.getItems().isEmpty()) {
%>

	<div class="header">My Cart</div>
	<div class="cart-container">

		<!-- ===== CART ITEMS ===== -->
		<div class="cart-items">
			<div class="cart-title">Items in Your Cart</div>

			<%
        for (CartItems item : cart.getItems().values()) {
        %>
			<div class="cart-item">
				<!--    <img src="<%= request.getAttribute("imagePath") %>" alt="Food Image" /> -->

				<div class="item-details">
					<div class="item-name"><%= item.getName() %></div>
					<div class="item-price">
						₹<%= item.getPrice() %></div>
					<div class="quantity">
						Qty:
						<%= item.getQuantity() %></div>
				</div>

				<div class="quantity-controls">
					<form action="cart" style="display: inline;">
						<input type="hidden" name="itemId" value="<%=item.getItemId()%>">
						<input type="hidden" name="action" value="update"> <input
							type="hidden" name="restaurantId" value="<%= restaurantId%>">
						<input type="hidden" name="quantity"
							value="<%= item.getQuantity() + 1 %>">
						<button class="quantity-btn">+</button>
					</form>

					<p><%= item.getQuantity() %></p>
					<form action="cart" style="display: inline;">
						<input type="hidden" name="itemId" value="<%= item.getItemId() %>">
						<input type="hidden" name="action" value="update"> <input
							type="hidden" name="restaurantId" value="<%= restaurantId%>">
						<input type="hidden" name="quantity"
							value="<%= item.getQuantity() - 1%>">
						<button class="quentity-btm" <% if(item.getQuantity() == 1){ %>
							disabled <% } %>>-</button>
					</form>

				</div>

				<div class="remove-btn">
					<form action="cart">
						<input type="hidden" name="itemId" value="<%= item.getItemId() %>">
						<input type="hidden" name="restaurantId"
							value="<%=session.getAttribute("oldRestaurantId") %>"> <input
							type="hidden" name="action" value="delete">
						<button class="remove-btm">Remove</button>
					</form>
				</div>
			</div>
			<%
        }
        %>
		</div>

		<div class="summary">
			<div class="summary-title">Order Summary</div>

			<div class="summary-row">
				<span>Subtotal</span> <span>₹<%=cart.getTotalPrice() %></span>
			</div>

			<div class="summary-row">
				<span>Delivery Fee</span> <span>₹40</span>
			</div>

			<div class="summary-row">
				<span>Tax</span> <span>₹25</span>
			</div>

			<div class="summary-row total">
				<span>Total</span> <span>₹<%=cart.getTotalPrice()+ 40 + 25 %>
				</span>
			</div>
			<div class="place-order">
				<form action="checkout.jsp">

					<input type="submit" value="Proceed to Checkout"
						class="btn proceed-to-checkout-btn"
						style="background-color: #ff3b3b; color: #ffffff; border: none; padding: 12px 20px; border-radius: 25px; font-size: 14px; font-weight: 600; cursor: pointer;"
						onmouseover="this.style.backgroundColor='#e60000'"
						onmouseout="this.style.backgroundColor='#ff3b3b'">
				</form>
			</div>
		</div>
	</div>
	<div class="add-more-items">
		<a
			href="menu?restaurantId=<%=session.getAttribute("oldRestaurantId") %>"
			class="btn add-more-items-btn">ADD More Items</a>
	</div>
	<%
} else {
%>

	<!-- ===== EMPTY CART ===== -->
	<div class="empty-cart-wrapper">
		<h2>Your Cart</h2>

		<div class="empty-cart-box">
			<p>Your cart is empty.</p>
			<a href="restaurant" class="add-items-btn">Add Items</a>
		</div>
	</div>

	<%
}
%>


</body>
</html>
