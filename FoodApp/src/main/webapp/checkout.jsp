<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>
/* ===== GLOBAL ===== */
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

/* ===== CHECKOUT CONTAINER ===== */
.container {
    background-color: #ffffff;
    width: 420px;
    padding: 30px 25px;
    border-radius: 14px;
    box-shadow: 0 10px 25px rgba(0, 0, 0, 0.3);
}

/* TITLE */
.container h2 {
    text-align: center;
    margin-bottom: 25px;
    color: #333;
}

/* FORM */
.container form {
    display: flex;
    flex-direction: column;
}

/* LABELS */
.container label {
    font-size: 14px;
    font-weight: 600;
    margin-bottom: 6px;
    color: #444;
}

/* TEXTAREA */
.container textarea {
    resize: none;
    min-height: 90px;
    padding: 10px;
    margin-bottom: 18px;
    border-radius: 8px;
    border: 1px solid #ccc;
    font-size: 14px;
}

/* SELECT */
.container select {
    padding: 10px;
    margin-bottom: 22px;
    border-radius: 8px;
    border: 1px solid #ccc;
    font-size: 14px;
}

/* SUBMIT BUTTON */
.container input[type="submit"] {
    padding: 12px;
    background-color: #ff3b3b;
    color: white;
    border: none;
    border-radius: 25px;
    font-size: 15px;
    font-weight: 600;
    cursor: pointer;
    transition: background-color 0.3s ease;
}

.container input[type="submit"]:hover {
    background-color: #e60000;
}
</style>
</head>

<body>
    <div class="container">
        <h2>Checkout</h2>
        <form action="checkout">
            <label for="address">Delivery Address</label>
            <textarea id="address" name="address" required></textarea>

            <label for="paymentMethod">Payment Method</label>
            <select name="paymentMethod" id="paymentMethod" required>
                <option value="">-- Select Payment Method --</option>
                <option value="Credit card">UPI</option>
                <option value="Debit card">Card</option>
                <option value="Cash on Delivery">Cash</option>
            </select>

            <input type="submit" value="Place Order">
        </form>
    </div>
</body>
</html>
