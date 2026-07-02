<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%@ page import="java.util.*" %>
<%@ page import="com.tap.Model.Order" %>

<%
List<Order> orders =
(List<Order>)request.getAttribute("orders");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Orders</title>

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
    padding:40px;
}

.container{
    max-width:1100px;
    margin:auto;
}

h1{
    text-align:center;
    margin-bottom:40px;
    font-size:42px;
}

.order-card{
    background:rgba(255,255,255,0.05);
    backdrop-filter:blur(10px);
    border-radius:20px;
    padding:25px;
    margin-bottom:25px;
    box-shadow:0 10px 30px rgba(0,0,0,.3);
}

.row{
    display:flex;
    justify-content:space-between;
    margin:12px 0;
}

.label{
    color:#ffd98e;
    font-weight:bold;
}

.value{
    color:white;
}

.status{
    color:#ff8c7a;
    font-weight:bold;
}

.home-btn{
    display:block;
    width:250px;
    text-align:center;
    margin:40px auto;
    padding:15px;
    border-radius:30px;
    text-decoration:none;
    background:#ffd98e;
    color:#222;
    font-weight:bold;
}

.empty{
    text-align:center;
    font-size:24px;
    margin-top:100px;
}

</style>

</head>
<body>

<div class="container">

<h1>My Orders</h1>

<%
if(orders != null && !orders.isEmpty())
{
    for(Order order : orders)
    {
%>

<div class="order-card">

    <div class="row">
        <span class="label">Order ID</span>
        <span class="value">#<%= order.getOrderId() %></span>
    </div>

    <div class="row">
        <span class="label">Restaurant ID</span>
        <span class="value"><%= order.getRestaurantId() %></span>
    </div>

    <div class="row">
        <span class="label">Order Date</span>
        <span class="value"><%= order.getOrderDate() %></span>
    </div>

    <div class="row">
        <span class="label">Payment</span>
        <span class="value"><%= order.getPaymentMethod() %></span>
    </div>

    <div class="row">
        <span class="label">Amount</span>
        <span class="value">₹<%= order.getTotalAmount() %></span>
    </div>

    <div class="row">
        <span class="label">Status</span>
        <span class="status"><%= order.getStatus() %></span>
    </div>

</div>

<%
    }
}
else
{
%>

<div class="empty">
    No Orders Found 🍔
</div>

<%
}
%>

<a href="RestaurantServlet" class="home-btn">
    Back To Home
</a>

</div>

</body>
</html>