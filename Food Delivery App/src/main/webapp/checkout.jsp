<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
 <link rel="stylesheet" href="style.css">

</head>
<body>

	<form action="checkout" method="post">

		<label for="address">Delivery Address:</label>
		<textarea id="address" name="address" required></textarea>
		<label for="paymentMethod">Payment Method:</label> <select
			name="paymentMethod" id="paymentMethod" required>
			<option value="Credit Card">Credit Card</option>
			<option value="UPI">UPI</option>
			<option value="Cash on Delivery">Cash on Delivery</option>

		</select> <input type="submit" value="place Order">
	</form>

</body>
</html>