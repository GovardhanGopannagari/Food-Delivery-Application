<%@page import="org.apache.jasper.tagplugins.jstl.core.ForEach"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    <%@page import= "java.util.List,com.gov.model.Restarent" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>FoodieGo | Online Food Delivery</title>
    <style>
    /* ================= RESET ================= */
* {
    margin: 0;
    padding: 0;
    box-sizing: border-box;
    font-family: "Poppins", Arial, sans-serif;
}

body {
    background: linear-gradient(135deg, #fdfbfb, #ebedee);
    min-height: 100vh;
}

/* ================= NAVBAR ================= */
.navbar {
    background: linear-gradient(135deg, #ff416c, #ff4b2b);
    color: white;
    padding: 18px 50px;
    display: flex;
    justify-content: space-between;
    align-items: center;
    box-shadow: 0 6px 20px rgba(0,0,0,0.2);
    position: sticky;
    top: 0;
    z-index: 1000;
}

.logo {
    font-size: 30px;
    font-weight: 800;
    letter-spacing: 1px;
}

.nav-items a {
    color: white;
    text-decoration: none;
    margin-left: 30px;
    font-size: 16px;
    font-weight: 500;
    position: relative;
    transition: 0.3s;
}

.nav-items a::after {
    content: "";
    position: absolute;
    left: 0;
    bottom: -5px;
    width: 0;
    height: 2px;
    background: white;
    transition: 0.3s;
}

.nav-items a:hover::after {
    width: 100%;
}

/* ================= HERO ================= */
.hero {
    background: linear-gradient(135deg, #ffffff, #f9f9f9);
    padding: 60px 20px;
    text-align: center;
}

.hero h1 {
    font-size: 38px;
    color: #222;
    margin-bottom: 10px;
}

.hero p {
    font-size: 18px;
    color: #555;
}

/* ================= RESTAURANT GRID ================= */
.restaurant-container {
    padding: 50px;
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
    gap: 35px;
}

/* remove default link style */
.restaurant-container a {
    text-decoration: none;
    color: inherit;
}

/* ================= CARD ================= */
.restaurant-card {
    background: rgba(255, 255, 255, 0.85);
    backdrop-filter: blur(10px);
    border-radius: 18px;
    overflow: hidden;
    box-shadow: 0 12px 30px rgba(0,0,0,0.12);
    transition: all 0.4s ease;
    position: relative;
}

.restaurant-card::before {
    content: "";
    position: absolute;
    inset: 0;
    background: linear-gradient(135deg, rgba(255,65,108,0.2), rgba(255,75,43,0.2));
    opacity: 0;
    transition: 0.4s;
}

.restaurant-card:hover::before {
    opacity: 1;
}

.restaurant-card:hover {
    transform: translateY(-12px) scale(1.02);
    box-shadow: 0 20px 45px rgba(0,0,0,0.25);
}

/* ================= IMAGE ================= */
.restaurant-card img {
    width: 100%;
    height: 170px;
    object-fit: cover;
    transition: transform 0.5s;
}

.restaurant-card:hover img {
    transform: scale(1.1);
}

/* ================= CONTENT ================= */
.card-content {
    padding: 18px;
    position: relative;
    z-index: 1;
}

.card-content h3 {
    margin-bottom: 6px;
    color: #222;
    font-size: 20px;
    font-weight: 700;
}

.card-content p {
    color: #666;
    font-size: 14px;
    margin-bottom: 8px;
}

/* ================= RATING ================= */
.rating {
    color: #27ae60;
    font-weight: 700;
    margin: 10px 0;
    font-size: 15px;
}

/* ================= BUTTON ================= */
.card-content button {
    width: 100%;
    padding: 10px;
    border: none;
    border-radius: 25px;
    background: linear-gradient(135deg, #ff416c, #ff4b2b);
    color: white;
    cursor: pointer;
    font-size: 15px;
    font-weight: 600;
    letter-spacing: 0.5px;
    transition: all 0.3s ease;
    box-shadow: 0 6px 15px rgba(255,65,108,0.4);
}

.card-content button:hover {
    transform: translateY(-2px);
    box-shadow: 0 10px 25px rgba(255,65,108,0.6);
}

/* ================= FOOTER ================= */
footer {
    background: linear-gradient(135deg, #111, #222);
    color: #ddd;
    text-align: center;
    padding: 22px;
    font-size: 14px;
    letter-spacing: 0.5px;
    margin-top: 40px;
}
    
    </style>
    
</head>
<body>

    <!-- NAVBAR -->
    <div class="navbar">
        <div class="logo">FoodieGo</div>
        <div class="nav-items">
            <a href="#">📍 Address</a>
            <a href="cart.jsp">🛒 Cart</a>
            <a href="login.html">👤 Login</a>
        </div>
    </div>

    <!-- HERO -->
    <div class="hero">
        <h1>Discover Restaurants Near You 🍴</h1>
        <p>Fast Delivery • Best Prices • Top Rated</p>
    </div>

    <!-- RESTAURANTS -->
    <div class="restaurant-container">
    
    
    
    <% List<Restarent>res=(List <Restarent>)request.getAttribute("allRestarent"); 
    
    
    for(Restarent r:res){
    
    %>
    <a  href="menu?restarentId=<%=r.getRestarentId()%>">
        
        <div class="restaurant-card">
           <img src="<%=r.getImageUrl() %>" alt="Not Available">
           <div class="card-content">
               <h3><%=r.getRestarentName() %></h3>
               <p><%=r.getAddress() %></p>
               <div class="rating">⭐ <%=r.getRating() %></div>
               <button>View Menu</button>
           </div>
       </div>  </a> <%} %>
    </div>

    <footer>
        © 2025 FoodieGo | Order Food Online
    </footer>

</body>
</html>
