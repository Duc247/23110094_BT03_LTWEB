<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin - Quản lý Category</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
body{background:linear-gradient(135deg,#4b79a1,#283e51);font-family:'Poppins',sans-serif;padding-top:50px;color:#fff}
.glass{background:rgba(255,255,255,.2);backdrop-filter:blur(10px);padding:25px;border-radius:15px;width:90%;margin:auto}
.btn-add{background:#00ffbf;color:black;font-weight:700}
</style>
</head>
<body>

<div class="glass">
    <h3 class="text-center fw-bold mb-3">🛠 Quản trị danh mục</h3>

    <div class="mb-3 d-flex justify-content-between">
        <a href="${pageContext.request.contextPath}/admin/category/add" class="btn btn-add">✨ Thêm danh mục</a>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-light fw-bold">Đăng xuất</a>
    </div>

    <table class="table table-bordered text-center text-light">
        <thead style="background:rgba(255,255,255,.25)">
        <tr><th>ID</th><th>Tên</th><th>Icons</th><th>User</th><th>Action</th></tr></thead>
        <tbody>
        <c:forEach items="${categories}" var="c">
            <tr>
                <td>${c.cateId}</td>
                <td>${c.cateName}</td>
                <td>${c.icons}</td>
                <td>${c.user.username}</td>
                <td>
                    <a class="btn btn-warning btn-sm" href="${pageContext.request.contextPath}/admin/category/edit?id=${c.cateId}">Sửa</a>
                    <a class="btn btn-danger btn-sm" onclick="return confirm('Chắc xóa?')"
                       href="${pageContext.request.contextPath}/admin/category/delete?id=${c.cateId}">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
