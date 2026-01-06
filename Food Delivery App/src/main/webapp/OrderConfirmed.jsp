<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<title>Order Confirmed</title>
<meta name="viewport" content="width=device-width, initial-scale=1.0">

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:"Poppins","Segoe UI",Arial,sans-serif;
}

body{
    background:linear-gradient(135deg,#fdfbfb,#ebedee);
    height:100vh;
    display:flex;
    justify-content:center;
    align-items:center;
}

/* Card */
.confirm-card{
    background:white;
    padding:40px 50px;
    border-radius:18px;
    text-align:center;
    box-shadow:0 15px 40px rgba(0,0,0,.15);
    max-width:420px;
    width:100%;
    animation:pop .6s ease;
}

@keyframes pop{
    0%{transform:scale(.7);opacity:0}
    100%{transform:scale(1);opacity:1}
}

/* Check icon */
.check{
    width:90px;
    height:90px;
    border-radius:50%;
    background:#48c479;
    color:white;
    display:flex;
    align-items:center;
    justify-content:center;
    font-size:46px;
    margin:0 auto 20px;
}

/* Text */
.confirm-card h1{
    color:#222;
    font-size:28px;
    margin-bottom:10px;
}

.confirm-card p{
    color:#666;
    font-size:15px;
    margin-bottom:25px;
}

/* Buttons */
.btn-group{
    display:flex;
    gap:12px;
    justify-content:center;
}

.btn{
    padding:10px 22px;
    border:none;
    border-radius:25px;
    font-size:14px;
    font-weight:600;
    cursor:pointer;
    transition:.3s;
}

.btn-primary{
    background:#ff6b35;
    color:white;
}

.btn-primary:hover{
    background:#e65a27;
}

.btn-outline{
    background:white;
    border:1.5px solid #ff6b35;
    color:#ff6b35;
}

.btn-outline:hover{
    background:#ff6b35;
    color:white;
}
</style>
</head>

<body>

<div class="confirm-card">
    <div class="check">✔</div>
    <h1>Order Confirmed!</h1>
    <p>
        Thank you for your order. 🎉 <br>
        Your delicious food is being prepared and will reach you soon.
    </p>

    <div class="btn-group">
        <a href="restarent">
            <button class="btn btn-outline">Order More</button>
        </a>
        <a href="restarent">
            <button class="btn btn-primary">Go to Home</button>
        </a>
    </div>
</div>

</body>
</html>
