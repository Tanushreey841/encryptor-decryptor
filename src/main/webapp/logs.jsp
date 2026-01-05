<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Activity Logs</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container py-5">
    <h3 class="text-center mb-4">My Activity Logs</h3>
    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>Action</th>
                <th>Original Text/File</th>
                <th>Result</th>
                <th>Date</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<String[]> logs = (List<String[]>) request.getAttribute("logs");
                if (logs == null || logs.isEmpty()) {
            %>
                <tr><td colspan="4" class="text-center">No logs found.</td></tr>
            <% } else {
                for (String[] log : logs) { %>
                <tr>
                    <td><%= log[0] %></td>
                    <td><pre><%= log[1] != null ? log[1] : "-" %></pre></td>
                    <td><pre><%= log[2] != null ? log[2] : "-" %></pre></td>
                    <td><%= log[3] %></td>
                </tr>
            <% } } %>
        </tbody>
    </table>
    <div class="text-center mt-3">
        <a href="dashboard.jsp" class="btn btn-outline-secondary">Back to Dashboard</a>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
