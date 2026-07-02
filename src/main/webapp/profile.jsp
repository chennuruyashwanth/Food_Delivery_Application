<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.tap.Model.User" %>

<%
User user = (User)session.getAttribute("user");

if(user == null){
    response.sendRedirect("login.html");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile</title>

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
}

/* Navbar */

.navbar{
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:25px 70px;
}

.logo{
    font-size:32px;
    font-weight:bold;
    color:#ff8c7a;
}

.logo span{
    color:white;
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

/* Profile Card */

.profile-container{
    display:flex;
    justify-content:center;
    align-items:center;
    padding:40px;
}

.profile-card{
    width:800px;
    background:rgba(255,255,255,0.05);
    backdrop-filter:blur(10px);
    border-radius:25px;
    padding:40px;
    box-shadow:0 15px 40px rgba(0,0,0,.4);
}

.profile-header{
    text-align:center;
    margin-bottom:40px;
}

.profile-avatar{
    width:120px;
    height:120px;
    border-radius:50%;
    background:#ffd98e;
    color:#222;
    display:flex;
    justify-content:center;
    align-items:center;
    font-size:45px;
    font-weight:bold;
    margin:auto;
    margin-bottom:20px;
}

.profile-header h1{
    font-size:40px;
}

.profile-header p{
    color:#cfcfcf;
    margin-top:10px;
}

.info-grid{
    display:grid;
    grid-template-columns:1fr 1fr;
    gap:25px;
}

.info-box{
    background:rgba(255,255,255,0.05);
    padding:20px;
    border-radius:15px;
}

.info-box label{
    display:block;
    color:#ffd98e;
    font-size:14px;
    margin-bottom:8px;
}

.info-box span{
    font-size:18px;
    font-weight:600;
}

.address-box{
    margin-top:25px;
    background:rgba(255,255,255,0.05);
    padding:20px;
    border-radius:15px;
}

.address-box label{
    display:block;
    color:#ffd98e;
    margin-bottom:10px;
}

.address-box p{
    line-height:1.6;
}

.profile-actions{
    display:flex;
    justify-content:center;
    gap:20px;
    margin-top:35px;
}

.btn{
    text-decoration:none;
    padding:15px 35px;
    border-radius:30px;
    font-weight:bold;
}

.home-btn{
    background:#ffd98e;
    color:#222;
}

.orders-btn{
    border:2px solid #ff8c7a;
    color:#ff8c7a;
}

.orders-btn:hover{
    background:#ff8c7a;
    color:white;
}

</style>

</head>
<body>

<nav class="navbar">

    <div class="logo">
        Food<span>ie</span>
    </div>

    <ul class="nav-links">
        <li><a href="RestaurantServlet">Home</a></li>
        <li><a href="cart.jsp">Cart</a></li>
        <li><a href="profile.jsp">Profile</a></li>
    </ul>

</nav>

<div class="profile-container">

    <div class="profile-card">

        <div class="profile-header">

            <div class="profile-avatar">
                <%= user.getUserName().substring(0,1).toUpperCase() %>
            </div>

            <h1><%= user.getUserName() %></h1>

            <p>Foodie Premium Member</p>

        </div>

        <div class="info-grid">

            <div class="info-box">
                <label>User ID</label>
                <span>#<%= user.getUserId() %></span>
            </div>

            <div class="info-box">
                <label>Email</label>
                <span><%= user.getEmail() %></span>
            </div>

            <div class="info-box">
                <label>Status</label>
                <span>Active</span>
            </div>

        </div>

        <div class="address-box">

            <label>Delivery Address</label>

            <p>
                <%= user.getAddress() %>
            </p>

        </div>

        <div class="profile-actions">

            <a href="RestaurantServlet" class="btn home-btn">
                Back To Home
            </a>

            <a href="orderHistory" class="btn orders-btn">
                My Orders
            </a>

        </div>

    </div>

</div>

</body>
</html>