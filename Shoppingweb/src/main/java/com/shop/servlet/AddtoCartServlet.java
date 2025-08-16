package com.shop.servlet;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.*;
import java.sql.*;

@WebServlet("/AddToCartServlet")
public class AddtoCartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        response.setContentType("text/plain");

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.getWriter().write("Please login first.");
            return;
        }

        int userId = Integer.parseInt(session.getAttribute("userId").toString());
        int productId = Integer.parseInt(request.getParameter("productId"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/shopping", "root", "29012002")) {

                // Check if product already in cart
                PreparedStatement check = con.prepareStatement(
                    "SELECT * FROM cart WHERE user_id = ? AND product_id = ?"
                );
                check.setInt(1, userId);
                check.setInt(2, productId);

                ResultSet rs = check.executeQuery();

                if (rs.next()) {
                    // Product exists, update quantity
                    PreparedStatement update = con.prepareStatement(
                        "UPDATE cart SET quantity = quantity + 1 WHERE user_id = ? AND product_id = ?"
                    );
                    update.setInt(1, userId);
                    update.setInt(2, productId);
                    update.executeUpdate();
                } else {
                    // Product not in cart, insert new row
                    PreparedStatement insert = con.prepareStatement(
                        "INSERT INTO cart (user_id, product_id, quantity) VALUES (?, ?, 1)"
                    );
                    insert.setInt(1, userId);
                    insert.setInt(2, productId);
                    insert.executeUpdate();
                }

                response.getWriter().write("Product added to cart!");
            }
        } catch (Exception e) {
            response.getWriter().write("Error: " + e.getMessage());
        }
    }
}