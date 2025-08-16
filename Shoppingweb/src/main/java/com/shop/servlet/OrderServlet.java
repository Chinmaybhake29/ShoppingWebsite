package com.shop.servlet;

import java.io.IOException;
import java.sql.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.getWriter().write("Please login first.");
            return;
        }

        int userId = Integer.parseInt(session.getAttribute("userId").toString());
        String productId = request.getParameter("productId"); // varchar(50) in DB

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/shopping", "root", "29012002")) {

            // Check if product already in orders
            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM orders WHERE user_id = ? AND product_id = ?"
            );
            check.setInt(1, userId);
            check.setString(2, productId);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                PreparedStatement update = con.prepareStatement(
                    "UPDATE orders SET quantity = quantity + 1 WHERE user_id = ? AND product_id = ?"
                );
                update.setInt(1, userId);
                update.setString(2, productId);
                update.executeUpdate();
            } else {
                PreparedStatement insert = con.prepareStatement(
                    "INSERT INTO orders (user_id, product_id, quantity) VALUES (?, ?, 1)"
                );
                insert.setInt(1, userId);
                insert.setString(2, productId);
                insert.executeUpdate();
            }

            response.getWriter().write("Product added to orders!");
        } catch (Exception e) {
            response.getWriter().write("Error: " + e.getMessage());
        }
    }
}
