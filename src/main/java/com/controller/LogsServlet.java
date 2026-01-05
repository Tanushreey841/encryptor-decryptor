package com.controller;

import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/LogsServlet")
public class LogsServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = (String) request.getSession().getAttribute("username");

        if (username == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        List<String[]> logs = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT action, original_text, result_text, timestamp FROM logs WHERE username=? ORDER BY timestamp DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String action = rs.getString("action");
                String originalText = rs.getString("original_text");
                String resultText = rs.getString("result_text");
                String timestamp = rs.getString("timestamp");
                System.out.println("Log found: " + action + ", " + originalText + ", " + resultText + ", " + timestamp);

                logs.add(new String[] { action, originalText, resultText, timestamp });
            }

            request.setAttribute("logs", logs);
            request.getRequestDispatcher("logs.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
