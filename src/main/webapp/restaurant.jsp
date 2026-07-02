<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@
    page import = "java.util.List, com.tap.Model.Restaurant"
     %>
<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Food Delivery App</title>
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
}

/* NAVBAR */

.navbar{
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:20px 80px;
    background:transparent;
}

.logo{
    font-size:32px;
    font-weight:bold;
    color:#ff8c7a;
}

.nav-links{
    display:flex;
    list-style:none;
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

/* HERO */

.hero{
    height:55vh;
    display:flex;
    justify-content:center;
    align-items:center;
    text-align:center;
}

.overlay h1{
    font-size:55px;
    margin-bottom:15px;
}

.overlay p{
    color:#d0d0d0;
    margin-bottom:25px;
    font-size:18px;
}

/* SEARCH */

.search-box{
    display:flex;
    justify-content:center;
    gap:10px;
}

.search-box input{
    width:400px;
    padding:15px;
    border:none;
    outline:none;
    border-radius:30px;
    background:rgba(255,255,255,0.08);
    color:white;
}

.search-box input::placeholder{
    color:#ccc;
}

.search-box button{
    padding:15px 25px;
    border:none;
    border-radius:30px;
    background:#ffd98e;
    color:#222;
    font-weight:bold;
    cursor:pointer;
}

/* RESTAURANT SECTION */

.restaurants{
    padding:40px 80px 80px;
}

.restaurants h2{
    font-size:40px;
    margin-bottom:30px;
}

/* GRID */

.restaurant-container{
    display:grid;
    grid-template-columns:repeat(auto-fill,minmax(320px,1fr));
    gap:30px;
}

.restaurant-container a{
    text-decoration:none;
}

/* CARD */

.card{
    background:rgba(255,255,255,0.05);
    backdrop-filter:blur(12px);
    border-radius:20px;
    overflow:hidden;
    border:1px solid rgba(255,255,255,0.08);
    transition:0.3s;
    box-shadow:0 8px 25px rgba(0,0,0,.3);
}

.card:hover{
    transform:translateY(-8px);
    box-shadow:0 12px 35px rgba(0,0,0,.4);
}

.card img{
    width:100%;
    height:220px;
    object-fit:cover;
}

.content{
    padding:20px;
}

.title-rating{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin-bottom:12px;
}

.title-rating h3{
    color:white;
    font-size:22px;
}

.rating{
    background:#ffd98e;
    color:#222;
    padding:6px 12px;
    border-radius:20px;
    font-weight:bold;
}

.cusine{
    color:#d0d0d0;
    margin-bottom:10px;
}

.details{
    color:#b8b8b8;
    margin-bottom:8px;
}

.content div span{
    color:#ff8c7a;
    font-weight:600;
}

/* RESPONSIVE */

@media(max-width:768px){

    .navbar{
        flex-direction:column;
        gap:15px;
        padding:20px;
    }

    .hero{
        height:45vh;
    }

    .overlay h1{
        font-size:35px;
    }

    .search-box{
        flex-direction:column;
        align-items:center;
    }

    .search-box input{
        width:90%;
    }

    .restaurants{
        padding:30px 20px;
    }
}

</style>
    <link
      rel="stylesheet"
      href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.1/css/all.min.css"
    />
  </head>

  <body>
    <!-- Navbar -->
    <nav class="navbar">
      <div class="logo">Foodie</div>

      <ul class="nav-links">
        <li><a href="RestaurantServlet">Home</a></li>
        <li><a href="login.html">Login</a></li>
        <li><a href="cart.jsp">Cart</a></li>
        <li><a href="profile.jsp">Profile</a></li>
      </ul>
    </nav>

    <!-- Hero Section -->
    <section class="hero">
      <div class="overlay">
        <h1>Discover the Best Food & Drinks</h1>

        <p>Order from your favourite restaurants</p>

       <form action="searchRestaurant" method="get" class="search-box">
		
		    <input type="text"
		           name="keyword"
		           placeholder="Search restaurants, cuisines..."
		           required>
		
		    <button type="submit">
		        Search
		    </button>

		</form>
      </div>
    </section>

    <!-- Restaurant Section -->

    <section class="restaurants">
      <h2>Popular Restaurants</h2>

      <div class="restaurant-container">
      
      <%
      
      List<Restaurant> allRestaurants = (List<Restaurant>)request.getAttribute("allRestaurants");
      
      for(Restaurant restaurant : allRestaurants) {
    	%>
    
     
       <a href="menu?RestaurantId=<%= restaurant.getRestaurantId() %>&RestaurantName=<%= restaurant.getName() %> " >
        <div class="card">
          <img
            src="<%= restaurant.getImageURL() %>"
          />
          <div class="content">
            <div class="title-rating">
              <h3><%= restaurant.getName() %></h3>
              <span class="rating"><%= restaurant.getRating() %> ★</span>
            </div>
            <p class="cusine"><%= restaurant.getCuisineType() %></p>
            <div class="details"><span><%= restaurant.getAddress() %></span></div>
            <div><span><%= restaurant.getDeliveryTime() %> Min</span></div>
          </div>
        </div>
       </a>
    
  	<%		
      }
  	
      
      %>
      </div>
      
    </section>
  </body>
</html>
