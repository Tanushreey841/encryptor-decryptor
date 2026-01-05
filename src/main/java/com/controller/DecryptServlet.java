package com.controller;

import javax.servlet.*;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;

@WebServlet("/DecryptServlet")
@MultipartConfig(maxFileSize = 10 * 1024 * 1024)  // 10MB
public class DecryptServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String encryptedText = request.getParameter("encryptedText");
        String key = request.getParameter("key");
        Part filePart = request.getPart("file");

        try {
            if (key == null || key.trim().isEmpty()) {
                throw new Exception("Key is required for decryption");
            }

            if (filePart != null && filePart.getSize() > 0) {
                // Decrypt file
                File uploads = new File(getServletContext().getRealPath("/") + "uploads");
                if (!uploads.exists()) uploads.mkdir();

                File encryptedFile = new File(uploads, filePart.getSubmittedFileName());
                filePart.write(encryptedFile.getAbsolutePath());

                String originalName = encryptedFile.getName().replace(".enc", "");
                File decryptedFile = new File(uploads, "decrypted_" + originalName);
                AESUtil.decryptFile(encryptedFile, decryptedFile, key);

                request.setAttribute("fileDownload", "uploads/" + decryptedFile.getName());
                request.setAttribute("resultText", "File decrypted successfully.");
                request.getRequestDispatcher("result.jsp").forward(request, response);

            } else if (encryptedText != null && !encryptedText.trim().isEmpty()) {
                // Decrypt text
                String decryptedText = AESUtil.decryptText(encryptedText.trim(), key);
                request.setAttribute("resultText", "Decrypted Text:<br><textarea readonly class='form-control'>" + decryptedText + "</textarea>");
                request.getRequestDispatcher("result.jsp").forward(request, response);

            } else {
                throw new Exception("Either upload a file or provide encrypted text.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
