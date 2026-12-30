<%@ page import="Model.Product" %>
<%@ page import="Dao.DaoCls" %>

<html>
<head>
    <title>Edit Product</title>
    <style>
        body { font-family: Arial; background-color: #f1f8e9; padding: 40px; }
        .box { background-color: white; width: 400px; margin: auto; padding: 30px; border-radius: 15px; }
        h2 { color: #1b5e20; text-align: center; }
        input, select { width: 100%; padding: 12px; margin: 8px 0; border: 1px solid #ccc; border-radius: 8px; }
        input[type=submit] { background-color: #2e7d32; color: white; border: none; font-weight: bold; cursor: pointer; }
    </style>
</head>
<body>

    <%
        int productId = Integer.parseInt(request.getParameter("productId"));
        Product product = new DaoCls().getProductById(productId);
    %>

    <div class="box">
        <h2>Edit Product</h2>

        <form action="UpdateProduct" method="post">
            <input type="hidden" name="productId" value="<%= product.getProductId() %>">

            Product Name
            <input type="text" name="productName" value="<%= product.getProductName() %>" required>

            Price
            <input type="number" step="0.01" name="price" value="<%= product.getPrice() %>" required>

            Quantity
            <input type="number" step="0.01" name="quantity" value="<%= product.getQuantity() %>" required>

            Unit
            <select name="unit">
                <option <%= product.getUnit().equals("kg") ? "selected" : "" %>>kg</option>
                <option <%= product.getUnit().equals("quintal") ? "selected" : "" %>>quintal</option>
                <option <%= product.getUnit().equals("dozen") ? "selected" : "" %>>dozen</option>
                <option <%= product.getUnit().equals("piece") ? "selected" : "" %>>piece</option>
                <option <%= product.getUnit().equals("litre") ? "selected" : "" %>>litre</option>
            </select>

            <input type="submit" value="Update">
        </form>
    </div>

</body>
</html>