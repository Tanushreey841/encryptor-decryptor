<!DOCTYPE html>
<html>
<head>
    <title>Decrypt Data</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container mt-5">
    <div class="card p-4 shadow">
        <h3 class="text-center text-success mb-4">Decrypt Data</h3>
        <form action="DecryptServlet" method="post" enctype="multipart/form-data">
            <label class="form-label">Decrypted Text (For simple encrypted text only)</label>
            <textarea name="encryptedText" class="form-control mb-3" rows="4"></textarea>
            <label class="form-label">Or Upload Encrypted File (.enc)</label>
            <input type="file" name="file" class="form-control mb-3">
            <label class="form-label">Enter Key</label>
            <input type="text" name="key" class="form-control mb-3" required>
            <div class="d-flex justify-content-between">
                <button type="submit" class="btn btn-success">Decrypt</button>
                <a href="dashboard.jsp" class="btn btn-secondary">Back to Dashboard</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
