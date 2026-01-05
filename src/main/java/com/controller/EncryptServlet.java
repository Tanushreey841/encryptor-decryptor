package com.controller;

import javax.servlet.*;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;

@WebServlet("/EncryptServlet")
@MultipartConfig(maxFileSize = 10 * 1024 * 1024)  // 10MB limit
public class EncryptServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String text = request.getParameter("inputText");
        Part filePart = request.getPart("file");
        String key, result;

        try {
            key = AESUtil.generateKey();

            if (filePart != null && filePart.getSize() > 0) {
                // Encrypt file -> save as .enc
                File uploads = new File(getServletContext().getRealPath("/") + "uploads");
                if (!uploads.exists()) uploads.mkdir();

                String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
                File originalFile = new File(uploads, fileName);
                filePart.write(originalFile.getAbsolutePath());

                File encryptedFile = new File(uploads, fileName + ".enc");
                AESUtil.encryptFile(originalFile, encryptedFile, key);

                result = "File encrypted successfully.<br><a href='uploads/" + encryptedFile.getName() + "' download>Download Encrypted File</a>";
                request.setAttribute("downloadLink", "uploads/" + encryptedFile.getName());

            } else if (text != null && !text.trim().isEmpty()) {
                // Encrypt text only
                String encryptedText = AESUtil.encryptText(text, key);
                result = "Encrypted Text:<br><textarea readonly class='form-control'>" + encryptedText + "</textarea>";
                request.setAttribute("encryptedText", encryptedText);

            } else {
                result = "No input provided!";
            }

            request.setAttribute("key", key);
            request.setAttribute("resultText", result);
            request.getRequestDispatcher("result.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("<h3>Error: " + e.getMessage() + "</h3>");
        }
    }
}
