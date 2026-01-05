<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="javax.servlet.http.HttpSession" %>
<%
    HttpSession sessionObj = request.getSession(false);
    if (sessionObj == null || sessionObj.getAttribute("username") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    String username = (String) sessionObj.getAttribute("username");
    String photo = (String) sessionObj.getAttribute("photoFilename");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dashboard - Secure Encryptor</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background: #f8f9fa; }
        .dashboard-card { max-width: 800px; margin: 50px auto; }
        .user-photo { width: 80px; height: 80px; border-radius: 50%; object-fit: cover; }
    </style>
</head>
<body>
<div class="container dashboard-card bg-white shadow p-4 rounded">
    <div class="d-flex align-items-center mb-4">
        <% if (photo != null) { %>
            <img src="uploads/<%= photo %>" class="user-photo me-3" alt="User Photo">
        <% } %>
        <h4>Welcome, <%= username %>!</h4>
    </div>
    <div class="row text-center">
        <div class="col-md-3">
            <a href="encrypt.jsp" class="btn btn-primary w-100">Encrypt Data</a>
        </div>
        <div class="col-md-3">
            <a href="decrypt.jsp" class="btn btn-secondary w-100">Decrypt Data</a>
        </div>
        <div class="col-md-3">
            <a href="LogsServlet" class="btn btn-info w-100">View Logs</a>
        </div>
        <div class="col-md-3">
            <a href="LogoutServlet" class="btn btn-danger w-100">Logout</a>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
