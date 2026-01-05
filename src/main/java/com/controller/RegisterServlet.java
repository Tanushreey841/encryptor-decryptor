package com.controller;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

@WebServlet("/RegisterServlet")
@MultipartConfig(maxFileSize = 5 * 1024 * 1024) // 5 MB profile picture limit
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        Part photoPart = request.getPart("photo");
        String photoFilename = null;

        try {
            // Save uploaded photo (if present)
            if (photoPart != null && photoPart.getSize() > 0) {
                File uploads = new File(getServletContext().getRealPath("/") + "user_photos");
                if (!uploads.exists()) uploads.mkdir();

                photoFilename = System.currentTimeMillis() + "_" + photoPart.getSubmittedFileName();
                File photoFile = new File(uploads, photoFilename);
                photoPart.write(photoFile.getAbsolutePath());
            }

            // Insert user data into DB
            try (Connection conn = DBConnection.getConnection()) {
                String sql = "INSERT INTO users (username, email, password, photo_filename) VALUES (?, ?, ?, ?)";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, username);
                ps.setString(2, email);
                ps.setString(3, password);
                ps.setString(4, photoFilename);
                ps.executeUpdate();
            }

            // Redirect back to login page
            response.sendRedirect("index.jsp?success=1");

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
