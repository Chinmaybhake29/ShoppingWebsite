package com.shop.servlet;

import java.io.IOException;
import java.io.OutputStream;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/products")
public class ProductServlet extends HttpServlet {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/shopping";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASS = "29012002";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Product> products = new ArrayList<>();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS)) {
                String sql = "SELECT pid, pname, ptype, pinfo, pprice, pquantity, image FROM product";
                try (PreparedStatement stmt = conn.prepareStatement(sql);
                     ResultSet rs = stmt.executeQuery()) {
                    while (rs.next()) {
                        Product p = new Product();
                        p.setPid(rs.getInt("pid"));
                        p.setPname(rs.getString("pname"));
                        p.setPtype(rs.getString("ptype"));
                        p.setPinfo(rs.getString("pinfo"));
                        p.setPprice(rs.getDouble("pprice"));
                        p.setPquantity(rs.getString("pquantity"));
                        p.setImage(rs.getBytes("image"));
                        products.add(p);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        request.setAttribute("products", products);
        request.getRequestDispatcher("index.jsp").forward(request, response);

    }
}

