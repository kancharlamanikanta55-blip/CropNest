<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String email = (String) session.getAttribute("email");
    if (email == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
<title>Farmer Dashboard</title>
<style>
*{margin:0;padding:0;box-sizing:border-box;font-family:Arial}
body{background:#f1f8e9;min-height:100vh}
.navbar{background:#1b5e20;color:#fff;padding:18px 40px;display:flex;justify-content:space-between;align-items:center}
.navbar h2{font-size:24px}
.navbar a{color:#fff;text-decoration:none;background:#c62828;padding:9px 18px;border-radius:20px;font-weight:bold}
.welcome{padding:35px 40px 10px}
.welcome h1{color:#1b5e20}
.welcome p{color:#555;margin-top:5px}
.cards{display:flex;gap:25px;padding:30px 40px;flex-wrap:wrap}
.card{background:#fff;width:250px;padding:30px;border-radius:18px;text-align:center;box-shadow:0 8px 20px rgba(0,0,0,.12)}
.card .icon{font-size:45px}
.card h3{color:#1b5e20;margin:15px 0 8px}
.card p{color:#666;font-size:14px;margin-bottom:18px}
.card a{display:inline-block;background:#2e7d32;color:#fff;text-decoration:none;padding:10px 22px;border-radius:20px;font-weight:bold}
</style>
</head>
<body>

<div class="navbar">
    <h2>🌾 CropNest</h2>
    <a href="LogoutController">Logout</a>
</div>

<div class="welcome">
    <h1>👨‍🌾 Farmer Dashboard</h1>
    <p>Welcome, <b><%= email %></b></p>
</div>

<div class="cards">
    <div class="card">
        <div class="icon">➕</div>
        <h3>Add Product</h3>
        <p>Add your crop or product</p>
        <a href="addProduct.jsp">Add</a>
    </div>

    <div class="card">
        <div class="icon">🥦</div>
        <h3>My Products</h3>
        <p>View your added products</p>
        <a href="myProducts.jsp">View</a>
    </div>

    <div class="card">
        <div class="icon">📦</div>
        <h3>Orders</h3>
        <p>View customer orders</p>
        <a href="farmerOrders.jsp">View</a>
    </div>
</div>

</body>
</html>