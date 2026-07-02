<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, com.tap.Model.Menu" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>Restaurant Menu</title>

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

/* HEADER */

.header{
    padding:30px 80px;
    border-bottom:1px solid rgba(255,255,255,0.08);
}

.header h1{
    font-size:42px;
    margin-bottom:10px;
}

.header p{
    color:#d0d0d0;
    font-size:16px;
}

/* MENU SECTION */

.menu-container{
    width:90%;
    margin:40px auto;
}

.menu-container h2{
    font-size:35px;
    margin-bottom:30px;
}

/* MENU CARD */

.menu-card{
    background:rgba(255,255,255,0.05);
    backdrop-filter:blur(10px);
    border-radius:20px;
    border:1px solid rgba(255,255,255,0.08);
    box-shadow:0 8px 25px rgba(0,0,0,.3);
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:25px;
    margin-bottom:25px;
    transition:.3s;
}

.menu-card:hover{
    transform:translateY(-5px);
    box-shadow:0 12px 30px rgba(0,0,0,.4);
}

.menu-info{
    flex:1;
}

.menu-name{
    font-size:28px;
    font-weight:bold;
    margin-bottom:10px;
}

.rating{
    color:#ffd98e;
    font-weight:bold;
    margin:10px 0;
}

.price{
    color:#ff8c7a;
    font-size:22px;
    font-weight:bold;
    margin-bottom:10px;
}

.food-type{
    color:#ffd98e;
    font-weight:600;
    margin-bottom:12px;
}

.description{
    color:#cfcfcf;
    line-height:1.7;
    max-width:700px;
}

/* IMAGE */

.menu-image{
    width:220px;
    position:relative;
    text-align:center;
}

.menu-image img{
    width:200px;
    height:160px;
    object-fit:cover;
    border-radius:15px;
}

/* ADD BUTTON */

.add-btn{
    position:absolute;
    left:50%;
    bottom:-15px;
    transform:translateX(-50%);
    background:#ffd98e;
    color:#222;
    border:none;
    padding:12px 35px;
    border-radius:30px;
    font-weight:bold;
    cursor:pointer;
    transition:.3s;
}

.add-btn:hover{
    transform:translateX(-50%) translateY(-2px);
}

/* RESPONSIVE */

@media(max-width:768px){

    .navbar{
        flex-direction:column;
        gap:15px;
        padding:20px;
    }

    .header{
        padding:25px;
        text-align:center;
    }

    .menu-card{
        flex-direction:column;
        gap:25px;
    }

    .menu-container{
        width:95%;
    }

    .menu-name{
        font-size:24px;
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
        <li><a href="login.html">Login</a></li>
        <li><a href="cart.jsp">Cart</a></li>
        <li><a href="#">Profile</a></li>
    </ul>
</nav>

<!-- HEADER -->

<div class="header">

<%
String restaurantName = request.getParameter("RestaurantName");

if(restaurantName == null){
    restaurantName = "Restaurant Menu";
}
%>

    <h1><%= restaurantName %></h1>
    <p>Fresh Food • Fast Delivery • Best Quality</p>

</div>

<!-- MENU ITEMS -->

<div class="menu-container">

    <h2>Recommended</h2>

    <%
    List<Menu> menusByRestaurantId =
            (List<Menu>)request.getAttribute("menusByRestaurantId");

    if(menusByRestaurantId != null){

        for(Menu menu : menusByRestaurantId){
    %>

    <div class="menu-card">

        <div class="menu-info">

            <div class="menu-name">
                <%= menu.getItemName() %>
            </div>

            <div class="rating">
                ⭐ 4.5
            </div>

            <div class="price">
                ₹<%= menu.getPrice() %>
            </div>

            <div class="food-type">
                <%= menu.getCategory() %>
            </div>

            <div class="description">
                <%= menu.getDescription() %>
            </div>

        </div>

        <form class="menu-image" action="cartServlet">

            <input type="hidden"
                   name="menuId"
                   value="<%= menu.getMenuId() %>">

            <input type="hidden"
                   name="restaurantId"
                   value="<%= menu.getRestaurantId() %>">

            <input type="hidden"
                   name="quantity"
                   value="1">

            <input type="hidden"
                   name="action"
                   value="add">

           <img src="<%= menu.getImageURL() %>"
    			 alt="<%= menu.getItemName() %>">
    			 
            <button class="add-btn">
                ADD
            </button>

        </form>

    </div>

    <%
        }
    }
    %>

</div>

</body>
</html>