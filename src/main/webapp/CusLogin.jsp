<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>Customer Login</title>
<style>
*{margin:0;padding:0;box-sizing:border-box;font-family:Arial}
body{background:linear-gradient(135deg,#1b5e20,#66bb6a);min-height:100vh;display:flex;align-items:center;justify-content:center}
.card{background:#fff;width:400px;padding:35px;border-radius:20px;text-align:center;box-shadow:0 15px 35px rgba(0,0,0,.3)}
h2{color:#1b5e20;margin-bottom:20px}
input{width:100%;padding:13px;margin:8px 0;border:2px solid #ddd;border-radius:10px}
input[type=submit]{background:#2e7d32;color:#fff;border:none;font-weight:bold;cursor:pointer}
.success{color:#2e7d32;background:#e8f5e9;padding:10px;border-radius:10px}
.error{color:#c62828;background:#ffebee;padding:10px;border-radius:10px}
a{color:#2e7d32;font-weight:bold;text-decoration:none}
</style></head>
<body><div class="card">
<h2>👨‍🌾 Customer Login</h2>
<% if("success".equals(request.getParameter("msg"))){ %>
<p class="success">✅ Registered successfully, login </p><% } %>
<% if("failed".equals(request.getParameter("msg"))){ %>
<p class="error">❌ Invalid email or password</p><% } %>
<form action="CustomerLogin" method="post">
<input type="email" name="email" placeholder="📧 Email" required>
<input type="password" name="password" placeholder="🔒 Password" required>
<input type="submit" value="Login">
</form><br>
<a href="CusIndex.jsp">New Customer? Register</a>
</div></body></html>