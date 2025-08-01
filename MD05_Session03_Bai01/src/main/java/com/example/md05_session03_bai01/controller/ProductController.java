package com.example.md05_session03_bai01.controller;

import com.example.md05_session03_bai01.model.Product;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProductController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        List<Product> productList = new ArrayList<>();
        productList.add(new Product(1, "Laptop Dell", 1500.0, "Máy mạnh mẽ"));
        productList.add(new Product(2, "Điện thoại Samsung", 1000.0, "Màn hình đẹp"));
        productList.add(new Product(3, "Tai nghe Sony", 300.0, "Âm thanh chất lượng"));

        req.setAttribute("products", productList);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/view/productList.jsp");
        dispatcher.forward(req, resp);
    }
}

