<!DOCTYPE html>
<html>
<head>
    <title>Result</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="card p-4 shadow text-center">
        <h3 class="text-primary mb-4">Operation Result</h3>
        <p><%= request.getAttribute("resultText") != null ? request.getAttribute("resultText") : "" %></p>

        <% if (request.getAttribute("key") != null) { %>
            <h5>Key (Save for later):</h5>
            <textarea readonly class="form-control mb-3"><%= request.getAttribute("key") %></textarea>
        <% } %>

        <% if (request.getAttribute("fileDownload") != null) { %>
            <a href="<%= request.getAttribute("fileDownload") %>" class="btn btn-success mt-2" download>Download Decrypted File</a>
        <% } %>

        <a href="dashboard.jsp" class="btn btn-secondary mt-3">Back to Dashboard</a>
    </div>
</div>
</body>
</html>
