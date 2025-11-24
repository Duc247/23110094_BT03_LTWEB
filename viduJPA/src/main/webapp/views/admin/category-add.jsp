<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Thêm Category</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
body{background:linear-gradient(135deg,#4b79a1,#283e51);font-family:'Poppins',sans-serif;color:#fff;height:100vh;display:flex;justify-content:center;align-items:center}
.form-box{width:420px;background:rgba(255,255,255,.15);padding:30px;border-radius:18px;backdrop-filter:blur(10px);box-shadow:0 10px 30px rgba(0,0,0,.4)}
.btn-save{background:#00ffbf;font-weight:bold;border:none}
.btn-save:hover{background:#00d69a;}
a{color:#fff;text-decoration:none}
</style>
</head>
<body>

<div class="form-box">
    <h4 class="text-center fw-bold mb-3">➕ Thêm Category mới</h4>

    <form action="${pageContext.request.contextPath}/admin/category/add" method="post">

        <div class="mb-3">
            <label class="form-label">Tên Category</label>
            <input type="text" name="cateName" class="form-control" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Icons</label>
            <input type="text" name="icons" class="form-control">
        </div>

        <button class="btn btn-save w-100 mt-2">Thêm mới</button>
    </form>

    <div class="text-center mt-3">
        <a onclick="history.back()">⬅ Quay lại</a>
    </div>
</div>

</body>
</html>
