<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import= "java.util.List,com.gov.model.Menu" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Menu</title>
     <style>
     /* ================= RESET ================= */
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:"Poppins", Arial, sans-serif;
}

body{
    background: linear-gradient(135deg,#fdfbfb,#ebedee);
    padding:0;
}

/* ================= NAVBAR ================= */
.navbar{
    background: linear-gradient(135deg,#ff416c,#ff4b2b);
    color:white;
    padding:18px 50px;
    display:flex;
    justify-content:space-between;
    align-items:center;
    box-shadow:0 6px 20px rgba(0,0,0,0.2);
    position:sticky;
    top:0;
    z-index:1000;
}

.logo{
    font-size:28px;
    font-weight:800;
    letter-spacing:1px;
}

.nav-items a{
    color:white;
    text-decoration:none;
    margin-left:28px;
    font-size:16px;
    font-weight:500;
    position:relative;
}

.nav-items a::after{
    content:"";
    position:absolute;
    left:0;
    bottom:-5px;
    width:0;
    height:2px;
    background:white;
    transition:.3s;
}

.nav-items a:hover::after{
    width:100%;
}

/* ================= TITLE ================= */
h1{
    text-align:center;
    margin:40px 0 30px;
    font-size:38px;
    color:#222;
}

/* ================= MENU GRID ================= */
.menu-container{
    padding:40px 60px 60px;
    display:grid;
    grid-template-columns:repeat(auto-fit,minmax(260px,1fr));
    gap:35px;
}

/* ================= CARD ================= */
.menu-card{
    background:rgba(255,255,255,0.9);
    backdrop-filter:blur(10px);
    border-radius:18px;
    overflow:hidden;
    box-shadow:0 12px 30px rgba(0,0,0,0.12);
    transition:.4s;
    position:relative;
}

.menu-card::before{
    content:"";
    position:absolute;
    inset:0;
    background:linear-gradient(135deg,rgba(255,65,108,.2),rgba(255,75,43,.2));
    opacity:0;
    transition:.4s;
}

.menu-card:hover::before{
    opacity:1;
}

.menu-card:hover{
    transform:translateY(-12px) scale(1.02);
    box-shadow:0 22px 45px rgba(0,0,0,.25);
}

/* ================= IMAGE ================= */
.menu-card img{
    width:100%;
    height:180px;
    object-fit:cover;
    transition:.5s;
}

.menu-card:hover img{
    transform:scale(1.1);
}

/* ================= DETAILS ================= */
.menu-details{
    padding:18px;
    position:relative;
    z-index:1;
}

.menu-details h3{
    font-size:20px;
    font-weight:700;
    color:#222;
    margin-bottom:6px;
}

.menu-details p{
    font-size:14px;
    color:#666;
    margin-bottom:10px;
}

/* ================= PRICE & RATING ================= */
.price-rating{
    display:flex;
    justify-content:space-between;
    align-items:center;
    margin:12px 0;
}

.price{
    font-weight:700;
    font-size:16px;
    color:#2c3e50;
}

.rating{
    font-weight:700;
    color:#f39c12;
}

/* ================= BUTTON ================= */
.menu-details input[type="submit"]{
    width:100%;
    padding:10px;
    border:none;
    border-radius:25px;
    background:linear-gradient(135deg,#ff416c,#ff4b2b);
    color:white;
    font-size:15px;
    font-weight:600;
    cursor:pointer;
    letter-spacing:.5px;
    transition:.3s;
    box-shadow:0 6px 15px rgba(255,65,108,.4);
}

.menu-details input[type="submit"]:hover{
    transform:translateY(-2px);
    box-shadow:0 10px 25px rgba(255,65,108,.6);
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

<h1>Our Menu</h1>

<div class="menu-container">

   <%    List<Menu> menu=(List<Menu>)request.getAttribute("menuByRestarentId");
   
   for(Menu m:menu){
   
   
   %>




    <div class="menu-card">
        <img src="<%=m.getImageUrl() %>" alt="Not Available">
        <div class="menu-details">
            <h3><%= m.getItemName() %></h3>
            <p><%= m.getDescription() %></p>
            <div class="price-rating">
                <span class="price">₹<%= m.getPrice() %></span>
                <span class="rating">⭐ <%=m.getRating() %></span>
            </div>
            <form action="cart">
            
            <input type="hidden" name="itemId" value="<%=m.getMenuId()%>">
            <input type="hidden" name="restarentId" value="<%=m.getRestarentId()%>">
            <input type="hidden" name="quantity" value=<%=1 %>>
            <input type="hidden" name="img" value=<%=m.getImageUrl() %>>
            <input type="hidden" name="action" value="add">
            <input type="submit" value="Add To Cart">
            
            </form>
          
        </div>
    </div><%} %>


</div>

</body>
</html>
            