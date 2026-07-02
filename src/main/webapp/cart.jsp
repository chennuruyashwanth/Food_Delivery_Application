<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.*"%>
<%@ page import="com.tap.Model.Cart"%>
<%@ page import="com.tap.Model.CartItem"%>

<%
Cart cart = (Cart) session.getAttribute("cart");
Integer restaurantId = (Integer) session.getAttribute("restaurantId");

double grandTotal = 0;
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Your Cart</title>

<style>

*{
	margin:0;
	padding:0;
	box-sizing:border-box;
	font-family:'Segoe UI',sans-serif;
}

body{
	min-height:100vh;
	background:linear-gradient(135deg,#1d1e30,#2c2f48);
	color:white;
	padding:30px 80px;
}

/* NAVBAR */

.navbar{
	display:flex;
	justify-content:space-between;
	align-items:center;
	margin-bottom:60px;
}

.logo{
	font-size:30px;
	font-weight:bold;
	color:#ff7b72;
}

.logo span{
	color:white;
}

.nav-links a{
	color:white;
	text-decoration:none;
	margin-left:30px;
	font-size:16px;
	transition:.3s;
}

.nav-links a:hover{
	color:#ffb347;
}

/* TITLE */

.cart-header h1{
	font-size:50px;
	margin-bottom:10px;
}

.cart-header p{
	color:#cfcfcf;
	margin-bottom:40px;
}

/* TABLE CARD */

.cart-card{
	background:rgba(255,255,255,0.05);
	backdrop-filter:blur(10px);
	border-radius:20px;
	padding:25px;
	box-shadow:0 8px 25px rgba(0,0,0,.3);
}

table{
	width:100%;
	border-collapse:collapse;
}

th{
	text-align:left;
	padding:20px;
	color:#ddd;
	font-size:15px;
}

td{
	padding:20px;
	border-top:1px solid rgba(255,255,255,0.08);
}

.item-name{
	font-size:18px;
	font-weight:600;
}

.price{
	color:#ff8c7a;
	font-weight:bold;
}

.total{
	color:#ff8c7a;
	font-weight:bold;
}

/* QUANTITY */

.qty-container{
	display:flex;
	align-items:center;
	gap:12px;
}

.qty-btn{
	width:35px;
	height:35px;
	border:none;
	border-radius:50%;
	background:#ffd98e;
	font-size:18px;
	cursor:pointer;
	font-weight:bold;
}

.qty-number{
	font-size:18px;
	font-weight:bold;
}

/* BUTTONS */

.remove-btn{
	padding:10px 20px;
	border:2px solid #ff8c7a;
	background:transparent;
	color:#ff8c7a;
	border-radius:30px;
	cursor:pointer;
	font-weight:600;
}

.remove-btn:hover{
	background:#ff8c7a;
	color:white;
}

/* TOTAL ROW */

.total-row{
	font-size:28px;
	font-weight:bold;
}

.total-row td{
	padding-top:30px;
}

.total-amount{
	color:#ff8c7a;
	text-align:right;
}

/* FOOTER BUTTONS */

.cart-footer{
	display:flex;
	justify-content:space-between;
	margin-top:30px;
	align-items:center;
}

.add-more-btn{
	padding:15px 30px;
	border-radius:30px;
	border:2px solid #ff8c7a;
	color:#ff8c7a;
	text-decoration:none;
	font-weight:bold;
}

.checkout-btn{
	padding:18px 45px;
	border:none;
	border-radius:35px;
	background:#ffd98e;
	color:#333;
	font-size:16px;
	font-weight:bold;
	cursor:pointer;
}

.checkout-btn:hover{
	transform:translateY(-2px);
}

/* EMPTY CART */

.empty-cart{
	text-align:center;
	margin-top:100px;
	font-size:28px;
}

.empty-cart a{
	display:inline-block;
	margin-top:20px;
	padding:15px 30px;
	background:#ffd98e;
	color:#222;
	text-decoration:none;
	border-radius:30px;
	font-weight:bold;
}

</style>

</head>

<body>

<!-- NAVBAR -->

<div class="navbar">
	<div class="logo"><span>Foodie</span></div>

	<div class="nav-links">
		<a href="RestaurantServlet">Home</a>
		<a href="login.html">Login</a>
		<a href="callRegisterServlet">Sign Up</a>
		<a href="profile.jsp">Profile</a>
	</div>
</div>

<%
if(cart != null && !cart.getItems().isEmpty()){
%>

<div class="cart-header">
	<h1>Your Cart</h1>
	<p>Review your selected food items</p>
</div>

<div class="cart-card">

	<table>

		<thead>
			<tr>
				<th>Item</th>
				<th>Price</th>
				<th>Total</th>
				<th>Quantity</th>
				<th>Action</th>
			</tr>
		</thead>

		<tbody>

		<%
		for(CartItem item : cart.getItems().values()){

			grandTotal += item.getTotalPrice();
		%>

			<tr>

				<td class="item-name">
					<%= item.getName() %>
				</td>

				<td class="price">
					₹<%= item.getPrice() %>
				</td>

				<td class="total">
					₹<%= item.getTotalPrice() %>
				</td>

				<td>

					<div class="qty-container">

						<form action="cartServlet" method="post">

							<input type="hidden" name="menuId"
								value="<%= item.getMenuId()%>">

							<input type="hidden" name="restaurantId"
								value="<%= restaurantId%>">
								
							<% if(item.getQuantity() -1 <=0) { %>
							<input type="hidden" name="action" value="delete">
							<% } else { %>
							<input type="hidden" name="action" value="update">

							<input type="hidden" name="quantity"
								value="<%= item.getQuantity()-1 <=0 ? 1 : item.getQuantity()-1 %>">
							<% } %>
							
							<button class="qty-btn">-</button>

						</form>

						<span class="qty-number">
							<%= item.getQuantity()%>
						</span>

						<form action="cartServlet" method="post">

							<input type="hidden" name="menuId"
								value="<%= item.getMenuId()%>">

							<input type="hidden" name="restaurantId"
								value="<%= restaurantId%>">

							<input type="hidden" name="action" value="update">

							<input type="hidden" name="quantity"
								value="<%= item.getQuantity()+1 %>">

							<button class="qty-btn">+</button>

						</form>

					</div>

				</td>

				<td>

					<form action="cartServlet" method="post">

						<input type="hidden" name="menuId"
							value="<%= item.getMenuId()%>">

						<input type="hidden" name="restaurantId"
							value="<%= restaurantId%>">

						<input type="hidden" name="action" value="delete">

						<button class="remove-btn">
							Remove
						</button>

					</form>

				</td>

			</tr>

		<%
		}
		%>

			<tr class="total-row">
				<td colspan="4">
					Grand Total
				</td>

				<td class="total-amount">
					₹<%= grandTotal %>
				</td>
			</tr>

		</tbody>

	</table>

</div>

<div class="cart-footer">

	<a href="menu?RestaurantId=<%= restaurantId %>" class="add-more-btn">
		Add More Items
	</a>

	<form action="checkout.jsp">

		<button class="checkout-btn">
			Proceed To Checkout
		</button>

	</form>

</div>

<%
}
else{
%>

<div class="empty-cart">

	<h2>Your Cart Is Empty 🛒</h2>

	<a href="RestaurantServlet">
		Add Items
	</a>

</div>

<%
}
%>

</body>
</html>