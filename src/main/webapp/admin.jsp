<%@ page import="java.util.List" %>
<%@ page import="Model.Product" %>
<%@ page import="Dao.DaoCls" %>

<html>
<head>
    <title>Admin</title>
    <style>
        body { font-family: Arial; background-color: #f1f8e9; padding: 40px; }
        h2 { color: #1b5e20; text-align: center; }
        table { width: 80%; margin: auto; background-color: white; border-collapse: collapse; }
        th { background-color: #1b5e20; color: white; padding: 12px; }
        td { padding: 12px; text-align: center; border-bottom: 1px solid #ddd; }
        .edit { color: #1565c0; font-weight: bold; text-decoration: none; }
        .delete { color: #c62828; font-weight: bold; text-decoration: none; }
    </style>
</head>
<body>

    <h2>Admin - All Products</h2>

    <%
        DaoCls dao = new DaoCls();
        List<Product> list = dao.getAllProducts();
    %>

    <table>
        <tr>
            <th>Product Name</th>
            <th>Price</th>
            <th>Quantity</th>
            <th>Edit</th>
            <th>Delete</th>
        </tr>

        <% for (Product product : list) { %>
        <tr>
            <td><%= product.getProductName() %></td>
            <td>Rs. <%= product.getPrice() %> / <%= product.getUnit() %></td>
            <td><%= product.getQuantity() %> <%= product.getUnit() %></td>
            <td>
                <a class="edit" href="editProduct.jsp?productId=<%= product.getProductId() %>">Edit</a>
            </td>
            <td>
                <a class="delete" href="DeleteProduct?productId=<%= product.getProductId() %>"
                   onclick="return confirm('Delete this product?')">Delete</a>
            </td>
        </tr>
        <% } %>
    </table>

</body>
</html>