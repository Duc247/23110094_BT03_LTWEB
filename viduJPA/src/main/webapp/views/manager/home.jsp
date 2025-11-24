<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Manager - Category</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<style>
body{background:linear-gradient(135deg,#11998e,#38ef7d);font-family:'Poppins',sans-serif;color:#fff;padding-top:50px}
.glass{background:rgba(255,255,255,.18);backdrop-filter:blur(10px);padding:20px;border-radius:15px;width:85%;margin:auto}
a.action{padding:5px 12px;border-radius:8px;color:#fff;text-decoration:none;margin:0 4px}
.edit{background:#ffc107}.delete{background:#dc3545}
.btn-add{background:#00c7ff;color:white;font-weight:bold}
</style>
</head>
<body>

<div class="glass">
    <h3 class="text-center fw-bold mb-3">📁 Danh mục của bạn</h3>

    <div class="mb-3 d-flex justify-content-between">
        <a href="${pageContext.request.contextPath}/manager/category/add" class="btn btn-add">➕ Thêm danh mục</a>
        <a href="${pageContext.request.contextPath}/logout" class="btn btn-light fw-bold">Đăng xuất</a>
    </div>

    <table class="table table-hover text-center text-light">
        <thead><tr><th>ID</th><th>Tên</th><th>Icons</th><th>Thao tác</th></tr></thead>
        <tbody>
        <c:forEach items="${categories}" var="c">
            <tr>
                <td>${c.cateId}</td>
                <td>${c.cateName}</td>
                <td>${c.icons}</td>
                <td>
                    <a class="action edit" href="${pageContext.request.contextPath}/manager/category/edit?id=${c.cateId}">Sửa</a>
                    <a class="action delete" onclick="return confirm('Xóa?')"
                       href="${pageContext.request.contextPath}/manager/category/delete?id=${c.cateId}">Xóa</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
