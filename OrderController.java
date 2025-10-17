package com.example.ecommerce.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.*;
import com.example.ecommerce.dao.DBConnection;
import java.sql.*;

public class OrderController extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String name = request.getParameter("name");
        String product = request.getParameter("product");
        String feedback = request.getParameter("feedback");
        int stars = Integer.parseInt(request.getParameter("stars"));

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO orders(name, product, feedback, stars) VALUES (?, ?, ?, ?)");
            ps.setString(1, name);
            ps.setString(2, product);
            ps.setString(3, feedback);
            ps.setInt(4, stars);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("index.html");
    }
}
