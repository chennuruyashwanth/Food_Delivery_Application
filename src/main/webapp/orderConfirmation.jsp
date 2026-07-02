<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.tap.Model.User" %>

<%
User user = (User) session.getAttribute("user");

if(user == null)
{
    response.sendRedirect("login.html");
    return;
}

Integer orderId = (Integer)session.getAttribute("orderId");
String paymentMode = (String)session.getAttribute("paymentMode");
Double totalAmount = (Double)session.getAttribute("totalAmount");

%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Order Confirmation</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:'Segoe UI',sans-serif;
}

body{
    min-height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
    background:linear-gradient(135deg,#1d1e30,#2c2f48);
}

.confirmation-card{
    width:650px;
    background:rgba(255,255,255,0.05);
    backdrop-filter:blur(10px);
    border-radius:20px;
    padding:40px;
    text-align:center;
    border:1px solid rgba(255,255,255,0.08);
    box-shadow:0 8px 25px rgba(0,0,0,.3);
}

.success-icon{
    width:100px;
    height:100px;
    border-radius:50%;
    background:#ffd98e;
    color:#222;
    font-size:50px;
    font-weight:bold;
    display:flex;
    justify-content:center;
    align-items:center;
    margin:auto;
    margin-bottom:20px;
}

h1{
    color:white;
    margin-bottom:10px;
}

.message{
    color:#cfcfcf;
    margin-bottom:25px;
}

.order-box{
    background:rgba(255,255,255,0.05);
    padding:20px;
    border-radius:15px;
    margin-bottom:25px;
}

.row{
    display:flex;
    justify-content:space-between;
    margin-bottom:15px;
}

.label{
    color:#cfcfcf;
}

.value{
    color:#ff8c7a;
    font-weight:bold;
}

.btn-group{
    display:flex;
    justify-content:center;
    gap:15px;
    margin-top:20px;
}

.home-btn{
    text-decoration:none;
    background:#ffd98e;
    color:#222;
    padding:12px 25px;
    border-radius:30px;
    font-weight:bold;
}

.order-btn{
    text-decoration:none;
    border:2px solid #ff8c7a;
    color:#ff8c7a;
    padding:12px 25px;
    border-radius:30px;
    font-weight:bold;
}

.thank-you{
    margin-top:20px;
    color:#d0d0d0;
}

</style>
</head>
<body>

<div class="confirmation-card">

    <div class="success-icon">✓</div>

    <h1>Order Confirmed!</h1>

    <p class="message">
        Thank you <%= user.getUserName() %>. Your order has been placed successfully.
    </p>
       
    <div class="order-box">

        <div class="row">
            <span class="label">Order ID</span>
            <span class="value">#<%= orderId %></span>
        </div>

        <div class="row">
            <span class="label">Payment Method</span>
            <span class="value"><%= paymentMode %></span>
        </div>

        <div class="row">
            <span class="label">Total Amount</span>
            <span class="value">₹<%= totalAmount %></span>
        </div>

        <div class="row">
            <span class="label">Status</span>
            <span class="value">Pending</span>
        </div>

    </div>

    <div class="btn-group">

        <a href="RestaurantServlet" class="home-btn">
            Back To Home
        </a>

        <a href="RestaurantServlet" class="order-btn">
            Order Again
        </a>

    </div>

    <div class="thank-you">
        🍽️ Your food is being prepared and will be delivered shortly.
    </div>

</div>

</body>
</html>