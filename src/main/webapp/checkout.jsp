<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.tap.Model.Cart" %>
<%@ page import="com.tap.Model.CartItem" %>

<%
Cart cart = (Cart)session.getAttribute("cart");

if(cart == null || cart.getItems().isEmpty()){
    response.sendRedirect("cart.jsp");
    return;
}

double subTotal = 0;
double deliveryFee = 50;
double platformFee = 9;

for(CartItem item : cart.getItems().values()){
    subTotal += item.getPrice() * item.getQuantity();
}

double grandTotal = subTotal + deliveryFee + platformFee;

session.setAttribute("totalAmount", grandTotal);
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Checkout</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

body{
    background:linear-gradient(135deg,#1d1e30,#2c2f48);
    color:white;
    min-height:100vh;
}

/* NAVBAR */

.navbar{
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:20px 80px;
}

.logo{
    color:#ff8c7a;
    font-size:32px;
    font-weight:bold;
}

.nav-links{
    list-style:none;
    display:flex;
    gap:30px;
}

.nav-links a{
    text-decoration:none;
    color:white;
    transition:.3s;
}

.nav-links a:hover{
    color:#ffd98e;
}

/* PAGE TITLE */

.page-title{
    padding:10px 80px 30px;
}

.page-title h1{
    font-size:45px;
}

.page-title p{
    color:#cfcfcf;
    margin-top:8px;
}

/* CONTAINER */

.container{
    width:90%;
    margin:auto;
    display:flex;
    gap:30px;
    align-items:flex-start;
}

/* GLASS CARD */

.customer-section,
.order-section{
    background:rgba(255,255,255,0.05);
    backdrop-filter:blur(10px);
    border-radius:20px;
    border:1px solid rgba(255,255,255,0.08);
    padding:30px;
    box-shadow:0 8px 25px rgba(0,0,0,.3);
}

.customer-section{
    flex:2;
}

.order-section{
    flex:1;
}

h2{
    margin-bottom:25px;
    color:white;
}

/* FORM */

.form-group{
    margin-bottom:18px;
}

label{
    display:block;
    margin-bottom:8px;
    font-weight:600;
    color:#ddd;
}

input,
textarea,
select{
    width:100%;
    padding:14px;
    border:none;
    border-radius:12px;
    background:rgba(255,255,255,0.08);
    color:white;
    outline:none;
}

input::placeholder,
textarea::placeholder{
    color:#bbb;
}

select option{
    color:black;
}

/* TABLE */

table{
    width:100%;
    border-collapse:collapse;
}

th{
    text-align:left;
    padding:12px;
    color:#ffd98e;
    border-bottom:1px solid rgba(255,255,255,0.1);
}

td{
    padding:12px;
    border-bottom:1px solid rgba(255,255,255,0.08);
}

/* TOTALS */

.bill-row{
    display:flex;
    justify-content:space-between;
    margin-top:15px;
    color:#ddd;
}

.grand-total{
    display:flex;
    justify-content:space-between;
    margin-top:20px;
    font-size:24px;
    font-weight:bold;
    color:#ff8c7a;
}

/* BUTTON */

.place-order{
    width:100%;
    margin-top:25px;
    padding:16px;
    border:none;
    border-radius:30px;
    background:#ffd98e;
    color:#222;
    font-size:16px;
    font-weight:bold;
    cursor:pointer;
    transition:.3s;
}

.place-order:hover{
    transform:translateY(-2px);
}

/* RESPONSIVE */

@media(max-width:900px){

    .container{
        flex-direction:column;
    }

    .navbar{
        flex-direction:column;
        gap:15px;
        padding:20px;
    }

    .page-title{
        padding:20px;
        text-align:center;
    }

    .customer-section,
    .order-section{
        width:100%;
    }
}

</style>
</head>

<body>

<!-- NAVBAR -->

<nav class="navbar">
    <div class="logo">Foodie</div>

    <ul class="nav-links">
        <li><a href="RestaurantServlet">Home</a></li>
        <li><a href="menu">Menu</a></li>
        <li><a href="cart.jsp">Cart</a></li>
        <li><a href="profile.jsp">Profile</a></li>
    </ul>
</nav>

<!-- TITLE -->

<div class="page-title">
    <h1>Checkout</h1>
    <p>Review your order and complete the payment</p>
</div>

<div class="container">

    <!-- CUSTOMER DETAILS -->

    <div class="customer-section">

        <h2>Delivery Details</h2>

        <form action="checkout" method="post">

            <div class="form-group">
                <label>Name</label>
                <input type="text" name="name" placeholder="Enter the Name" required>
            </div>

            <div class="form-group">
                <label>Mobile Number</label>
                <input type="text" name="phone" placeholder="Enter the mobile number" required>
            </div>

            <div class="form-group">
                <label>Email</label>
                <input type="email" name="email" placeholder="Enter the email" required>
            </div>

            <div class="form-group">
                <label>Delivery Address</label>
                <textarea rows="4" name="address" placeholder="Enter the delivery address" required></textarea>
            </div>

            <div class="form-group">
                <label>Payment Method</label>

               	<select name="paymentMode">
				    <option value="cashOnDelivery">Cash On Delivery</option>
				    <option value="onlinePayment">Online Payment</option>
				</select>
            </div>

            <button type="submit" class="place-order">
                Place Order
            </button>

        </form>

    </div>

    <!-- ORDER SUMMARY -->

    <div class="order-section">

        <h2>Order Summary</h2>

        <table>

            <tr>
                <th>Item</th>
                <th>Qty</th>
                <th>Price</th>
            </tr>

            <%
            for(CartItem item : cart.getItems().values()){
            %>

            <tr>
                <td><%= item.getName() %></td>
                <td><%= item.getQuantity() %></td>
                <td>₹<%= item.getPrice() * item.getQuantity() %></td>
            </tr>

            <%
            }
            %>

        </table>

        <div class="bill-row">
            <span>Subtotal</span>
            <span>₹<%= subTotal %></span>
        </div>

        <div class="bill-row">
            <span>Delivery Fee</span>
            <span>₹<%= deliveryFee %></span>
        </div>

        <div class="bill-row">
            <span>Platform Fee</span>
            <span>₹<%= platformFee %></span>
        </div>

        <div class="grand-total" name="total">
            <span>Total</span>
            <span>₹<%= grandTotal %></span>
        </div>

    </div>

</div>

</body>
</html>