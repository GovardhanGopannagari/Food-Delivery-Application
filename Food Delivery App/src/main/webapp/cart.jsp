<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.gov.model.*,java.util.*" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>My Cart</title>

<meta name="viewport" content="width=device-width, initial-scale=1.0">

<style>
/* ================= RESET ================= */
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:"Poppins", "Segoe UI", sans-serif;
}

body{
    background: linear-gradient(135deg,#fdfbfb,#ebedee);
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

/* ================= LAYOUT ================= */
.container{
    max-width:1200px;
    margin:40px auto;
    display:flex;
    gap:30px;
    padding:0 25px;
}

/* ================= CART ================= */
.cart{
    flex:3;
    background:rgba(255,255,255,0.9);
    backdrop-filter:blur(10px);
    border-radius:18px;
    padding:25px;
    box-shadow:0 12px 30px rgba(0,0,0,.12);
}

.cart h2{
    margin-bottom:25px;
    font-size:26px;
    color:#222;
}

/* ================= CART ITEM ================= */
.cart-item{
    display:flex;
    justify-content:space-between;
    align-items:center;
    border-bottom:1px solid #eee;
    padding:18px 0;
}

.cart-item:last-child{
    border-bottom:none;
}

.cart-left{
    display:flex;
    align-items:center;
    gap:20px;
}

.cart-item img{
    width:110px;
    height:85px;
    border-radius:12px;
    object-fit:cover;
    transition:.4s;
}

.cart-item:hover img{
    transform:scale(1.05);
}

.item-details h4{
    margin-bottom:5px;
    font-size:18px;
}

.item-details p{
    font-size:14px;
    color:#777;
}

/* ================= ACTIONS ================= */
.item-actions{
    text-align:right;
}

.price{
    font-weight:700;
    font-size:16px;
    display:block;
    margin-bottom:8px;
}

.qty{
    display:flex;
    align-items:center;
    gap:10px;
    justify-content:flex-end;
}

.quantity-btn{
    padding:6px 14px;
    border:none;
    background:linear-gradient(135deg,#ff416c,#ff4b2b);
    color:white;
    border-radius:6px;
    cursor:pointer;
    font-size:16px;
    transition:.3s;
}

.quantity-btn:hover{
    transform:scale(1.1);
}

.quantity-btn:disabled{
    background:#ccc;
    cursor:not-allowed;
    transform:none;
}

.remove-btn{
    background:none;
    border:none;
    color:#e74c3c;
    cursor:pointer;
    margin-top:8px;
    font-weight:600;
}

.add-more-items{
    margin-top:12px;
}

.add-more-items .button{
    padding:7px 16px;
    border:1.5px solid #ff416c;
    background:white;
    color:#ff416c;
    border-radius:20px;
    cursor:pointer;
    font-weight:600;
    transition:.3s;
}

.add-more-items .button:hover{
    background:#ff416c;
    color:white;
}

/* ================= SUMMARY ================= */
.summary{
    flex:1;
    background:rgba(255,255,255,0.9);
    backdrop-filter:blur(10px);
    border-radius:18px;
    padding:25px;
    height:fit-content;
    box-shadow:0 12px 30px rgba(0,0,0,.12);
    position:sticky;
    top:100px;
}

.summary h3{
    margin-bottom:20px;
    font-size:22px;
}

.summary div{
    display:flex;
    justify-content:space-between;
    margin-bottom:12px;
    font-size:15px;
}

.checkout-btn{
    width:100%;
    padding:12px;
    background:linear-gradient(135deg,#ff416c,#ff4b2b);
    color:white;
    border:none;
    border-radius:30px;
    font-size:16px;
    font-weight:700;
    cursor:pointer;
    letter-spacing:.5px;
    transition:.3s;
    box-shadow:0 6px 15px rgba(255,65,108,.4);
}

.checkout-btn:hover{
    transform:translateY(-2px);
    box-shadow:0 10px 25px rgba(255,65,108,.6);
}

/* ================= EMPTY CART BUTTON ================= */
.button{
    padding:8px 18px;
    border:1.5px solid #ff416c;
    background:white;
    color:#ff416c;
    border-radius:20px;
    cursor:pointer;
    font-weight:600;
}

/* ================= RESPONSIVE ================= */
@media(max-width:900px){
    .container{
        flex-direction:column;
    }
    .item-actions{
        text-align:left;
    }
    .summary{
        position:static;
    }
}

</style>
</head>

<body>

<!-- NAVBAR -->
<div class="navbar">
    <div class="logo">FoodieGo</div>
    <div class="nav-items">
        <a href="restarent">🍴 Restaurants</a>
        <a href="cart.jsp">🛒 Cart</a>
        <a href="login.html">👤 Login</a>
    </div>
</div>

<div class="container">

<!-- CART -->
<div class="cart">
<h2>Your Cart</h2>

<%
Cart cart=(Cart)session.getAttribute("cart");
Integer restarentId=(Integer)session.getAttribute("oldRestarentId");

if(cart!=null && !cart.getItems().isEmpty()){
for(CartItem item:cart.getItems().values()){
%>

<div class="cart-item">

    <div class="cart-left">
        <img src="<%=item.getImg()%>">
        <div class="item-details">
            <h4><%=item.getName()%></h4>
            <p>Spicy & aromatic</p>
        </div>
    </div>

    <div class="item-actions">
        <span class="price">₹<%=item.getPrice()%></span>

        <div class="qty">
            <form action="cart">
                <input type="hidden" name="itemId" value="<%=item.getItemId()%>">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="restarentId" value="<%=restarentId%>">
                <input type="hidden" name="quantity" value="<%=item.getQuantity()+1%>">
                <button class="quantity-btn">+</button>
            </form>

            <span><%=item.getQuantity()%></span>

            <form action="cart">
                <input type="hidden" name="itemId" value="<%=item.getItemId()%>">
                <input type="hidden" name="action" value="update">
                <input type="hidden" name="restarentId" value="<%=restarentId%>">
                <input type="hidden" name="quantity" value="<%=item.getQuantity()-1%>">
                <button class="quantity-btn" <%if(item.getQuantity()==1){%>disabled<%}%>>-</button>
            </form>
        </div>

        <form action="cart">
            <input type="hidden" name="itemId" value="<%=item.getItemId()%>">
            <input type="hidden" name="restarentId" value="<%=restarentId%>">
            <input type="hidden" name="action" value="remove">
            <button class="remove-btn">Remove</button>
        </form>

        <div class="add-more-items">
            <a href="menu?restarentId=<%=restarentId%>">
                <button class="button">Add More Items</button>
            </a>
        </div>
    </div>
</div>

<% } } else { %>

<p>Your cart is empty</p>
<a href="restarent"><button class="button">Add Items</button></a>

<% } %>

</div>

<!-- SUMMARY -->
<div class="summary">
    <h3>Order Summary</h3>
    <div><span>Subtotal</span><span>₹<%=cart!=null?cart.getTotalPrice():0%></span></div>
    <div><span>Delivery</span><span>₹40</span></div>
    <hr>
    <div><strong>Total</strong><strong>₹<%=cart!=null?(cart.getTotalPrice()+40):0%></strong></div>
  <form action="checkout.jsp" method="post">
    <button class="checkout-btn" type="submit">Proceed to Checkout</button>
</form>

</div>

</div>

</body>
</html>
