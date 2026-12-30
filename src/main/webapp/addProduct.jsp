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
<title>Add Product</title>
<style>
*{margin:0;padding:0;box-sizing:border-box;font-family:Arial}
body{background:linear-gradient(135deg,#1b5e20,#66bb6a);min-height:100vh;display:flex;align-items:center;justify-content:center;padding:25px}
.card{background:#fff;width:450px;padding:35px;border-radius:20px;box-shadow:0 15px 35px rgba(0,0,0,.3)}
h2{color:#1b5e20;text-align:center;margin-bottom:20px}
input,select{width:100%;padding:13px;margin:8px 0;border:2px solid #ddd;border-radius:10px;font-family:Arial}
input[type=submit]{background:#2e7d32;color:#fff;border:none;font-weight:bold;cursor:pointer}
.success{color:#2e7d32;background:#e8f5e9;padding:10px;border-radius:10px;text-align:center}
.error{color:#c62828;background:#ffebee;padding:10px;border-radius:10px;text-align:center}
a{display:block;text-align:center;color:#2e7d32;font-weight:bold;text-decoration:none;margin-top:15px}
</style>
</head>
<body>
<div class="card">
<h2>➕ Add Product</h2>

<% if("success".equals(request.getParameter("msg"))){ %>
<p class="success">✅ Product added successfully</p>
<% } %>
<% if("failed".equals(request.getParameter("msg"))){ %>
<p class="error">❌ Product not added, try again</p>
<% } %>

<form action="AddProduct" method="post">
    <input type="text" name="productName" placeholder="🥦 Product Name" required>
    <input type="number" step="0.01" name="price" placeholder="💰 Price" required>
    <input type="number" step="0.01" name="quantity" placeholder="⚖️ Quantity" required>

    <select name="unit" required>
        <option value="">Select Unit</option>
        <option>kg</option>
        <option>quintal</option>
        <option>dozen</option>
        <option>piece</option>
        <option>litre</option>
    </select>

    <input type="submit" value="Add Product">
</form>

<a href="farmerDashboard.jsp">← Back to Dashboard</a>
</div>
</body>
</html>