<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <title>Order Confirmed | FoodExpress</title>
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />

    <style>
      /* ===== GLOBAL RESET ===== */
      * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
        font-family: "Segoe UI", Tahoma, Geneva, Verdana, sans-serif;
      }

      body {
        background-color: #111010;
        min-height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
      }

      /* ===== CONFIRMATION CARD ===== */
      .confirmation-container {
        background-color: #ffffff;
        padding: 40px 30px;
        width: 420px;
        border-radius: 16px;
        text-align: center;
        box-shadow: 0 12px 30px rgba(0, 0, 0, 0.4);
      }

      /* CHECK ICON */
      .check-icon {
        width: 70px;
        height: 70px;
        border-radius: 50%;
        background-color: #ff3b3b;
        display: flex;
        justify-content: center;
        align-items: center;
        margin: 0 auto 20px;
      }

      .check-icon::before {
        content: "✓";
        color: #ffffff;
        font-size: 38px;
        font-weight: bold;
      }

      /* TITLE */
      .confirmation-container h2 {
        font-size: 24px;
        color: #333;
        margin-bottom: 10px;
      }

      /* MESSAGE */
      .confirmation-container p {
        font-size: 15px;
        color: #666;
        margin-bottom: 25px;
        line-height: 1.6;
      }

      /* ORDER DETAILS */
      .order-details {
        background-color: #f9f9f9;
        padding: 15px;
        border-radius: 10px;
        margin-bottom: 25px;
        text-align: left;
      }

      .order-details div {
        display: flex;
        justify-content: space-between;
        font-size: 14px;
        margin-bottom: 8px;
        color: #444;
      }

      .order-details div:last-child {
        margin-bottom: 0;
      }

      /* BUTTONS */
      .action-buttons {
        display: flex;
        gap: 12px;
      }

      .action-buttons a {
        flex: 1;
        padding: 12px;
        text-decoration: none;
        border-radius: 25px;
        font-size: 14px;
        font-weight: 600;
        text-align: center;
        transition: all 0.3s ease;
      }

      /* PRIMARY BUTTON */
      .btn-primary {
        background-color: #ff3b3b;
        color: #ffffff;
      }

      .btn-primary:hover {
        background-color: #e60000;
      }

      /* SECONDARY BUTTON */
      .btn-secondary {
        border: 2px solid #ff3b3b;
        color: #ff3b3b;
        background-color: transparent;
      }

      .btn-secondary:hover {
        background-color: #ff3b3b;
        color: #ffffff;
      }
    </style>
  </head>

  <body>
    <div class="confirmation-container">
      <div class="check-icon"></div>

      <h2>Order Confirmed!</h2>
      <p>
        Thank you for your order. Your delicious food is being prepared and will
        be delivered soon.
      </p>

      <div class="order-details">
        <div>
          <span>Order ID</span>
          <span><%=request.getAttribute("orderId") %></span>
        </div>
        <div>
          <span>Payment Method</span>
          <span><%=request.getAttribute("paymentMethod") %></span>
        </div>
        <div>
          <span>Total Amount</span>
          <span>₹<%=request.getAttribute("totalAmount") %></span>
        </div>
      </div>

      <div class="action-buttons">
        <a href="restaurant" class="btn-secondary">Order More</a>
        <a href="orders" class="btn-primary">View Orders</a>
      </div>
    </div>
  </body>
</html>