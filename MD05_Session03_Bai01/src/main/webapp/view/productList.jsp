<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*, com.example.md05_session03_bai01.model.Product" %>

<html>
<head>
    <title>Danh sách sản phẩm</title>
</head>
<body>
<h2>Danh sách sản phẩm</h2>
<table border="1">
    <tr>
        <th>ID</th><th>Tên</th><th>Giá</th><th>Mô tả</th>
    </tr>
    <%
        List<Product> list = (List<Product>) request.getAttribute("products");
        if (list != null) {
            for (Product p : list) {
    %>
    <tr>
        <td><%= p.getId() %></td>
        <td><%= p.getName() %></td>
        <td><%= p.getPrice() %></td>
        <td><%= p.getDescription() %></td>
    </tr>
    <% } } %>
</table>
</body>
</html>
