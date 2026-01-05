<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Encrypt Data</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5 p-4 bg-white rounded shadow">
    <h2 class="text-center mb-4">Encrypt Text or File</h2>
    <form method="post" action="EncryptServlet" enctype="multipart/form-data">
        <div class="mb-3">
            <label for="inputText" class="form-label">Enter Text</label>
            <textarea class="form-control" id="inputText" name="inputText" rows="4" placeholder="Leave empty if uploading file"></textarea>
        </div>
        <div class="mb-3">
            <label for="file" class="form-label">Or Upload File (PDF/JPEG/PNG, Max 10MB)</label>
            <input type="file" class="form-control" name="file" id="file">
        </div>
        <button type="submit" class="btn btn-primary">Encrypt</button>
    </form>
</div>
</body>
</html>
