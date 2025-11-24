<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Sửa Category</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{background:linear-gradient(135deg,#11998e,#38ef7d);font-family:'Poppins',sans-serif;color:#fff;
height:100vh;display:flex;align-items:center;justify-content:center}
.form-box{width:450px;background:rgba(255,255,255,.18);backdrop-filter:blur(12px);
padding:30px;border-radius:20px;box-shadow:0 10px 35px rgba(0,0,0,.4)}
.btn-update{background:#ffc107;font-weight:bold;border:none}
.btn-update:hover{background:#e0ac00}
</style>
</head>

<body>

<div class="form-box">
    <h4 class="text-center fw-bold mb-4">✏️ Cập nhật Category</h4>

    <form action="${pageContext.request.contextPath}/admin/category/edit" method="post">
        
        <input type="hidden" name="id" value="${cate.cateId}">

        <div class="mb-3">
            <label class="form-label">Tên Category</label>
            <input type="text" class="form-control" name="cateName"
                   value="${cate.cateName}" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Icons</label>
            <input type="text" class="form-control" name="icons"
                   value="${cate.icons}">
        </div>

        <button class="btn btn-update w-100 mt-2">Cập nhật</button>
    </form>

    <div class="text-center mt-3">
        <a onclick="history.back()" class="text-white">⬅ Quay lại</a>
    </div>

</div>

</body>
</html>