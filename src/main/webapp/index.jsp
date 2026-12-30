<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Farmer Market</title>
<style>
*{margin:0;padding:0;box-sizing:border-box;font-family:Arial,sans-serif}
body{background:linear-gradient(135deg,#1b5e20,#66bb6a);min-height:100vh;display:flex;align-items:center;justify-content:center;padding:20px}
.card{background:#fff;width:100%;max-width:450px;padding:40px 30px;border-radius:20px;text-align:center;box-shadow:0 15px 35px rgba(0,0,0,.3)}
.icon{font-size:55px}
h1{color:#1b5e20;font-size:36px;margin:10px 0 5px}
p{color:#666;margin-bottom:30px}
a{display:block;text-decoration:none;padding:15px;margin:12px 0;border-radius:12px;font-size:17px;font-weight:bold;transition:.3s}
a:hover{transform:translateY(-3px);box-shadow:0 8px 15px rgba(0,0,0,.2)}
.farmer{background:#2e7d32;color:#fff}
.customer{background:#f9a825;color:#fff}
.admin{background:#37474f;color:#fff}
.products{background:#fff;color:#2e7d32;border:2px solid #2e7d32}
</style>
</head>
<body>
<div class="card">
<div class="icon">🌾</div>
<h1>Farmer Market</h1>
<p>Fresh products ....</p>
<a class="farmer" href="admin.jsp">👨‍🌾 Admin</a>
<a class="farmer" href="Farindex.jsp">👨‍🌾 Farmer Register</a>
<a class="farmer" href="Farlogin.jsp">👨‍🌾 Farmer Login</a>
<a class="customer" href="CusIndex.jsp">🛒 Customer Register</a>
<a class="customer" href="CusLogin.jsp">🛒 Customer Login</a>

</div>
</body>
</html>