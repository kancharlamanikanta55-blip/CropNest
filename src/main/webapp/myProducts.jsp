<%@ page import="java.util.List" %>
<%@ page import="Model.Product" %>
<%@ page import="Dao.DaoCls" %>

<html>
<head>
    <title>All Products</title>
    <style>
        body { font-family: Arial; background-color: #f1f8e9; padding: 40px; }
        h2 { color: #1b5e20; text-align: center; }
        table { width: 70%; margin: auto; background-color: white; border-collapse: collapse; }
        th { background-color: #1b5e20; color: white; padding: 12px; }
        td { padding: 12px; text-align: center; border-bottom: 1px solid #ddd; }
    </style>
</head>
<body>

    <h2>All Products</h2>

    <%
        DaoCls dao = new DaoCls();
        List<Product> list = dao.getAllProducts();
    %>

    <table>
        <tr>
            <th>Product Name</th>
            <th>Price</th>
            <th>Quantity</th>
        </tr>

        <%
            for (Product product : list) {
        %>
        <tr>
            <td><%= product.getProductName() %></td>
            <td>Rs. <%= product.getPrice() %> / <%= product.getUnit() %></td>
            <td><%= product.getQuantity() %> <%= product.getUnit() %></td>
        </tr>
        <%
            }
        
        %>
        
    </table>
     <a href="index.jsp"> Back To Home Page</a>
</body>
</html> 