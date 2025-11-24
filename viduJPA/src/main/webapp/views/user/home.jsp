<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Quản lý Category - User</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
      rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap"
      rel="stylesheet">

<style>
    body {
        font-family: 'Poppins', sans-serif;
        background: linear-gradient(135deg, #3a7bd5, #00d2ff);
        height: 100vh;
        overflow-y: auto;
        padding-top: 50px;
        color: #fff;
    }
    .glass {
        background: rgba(255,255,255,.18);
        backdrop-filter: blur(10px);
        border-radius: 15px;
        padding: 20px;
        width: 85%;
        margin: auto;
        box-shadow: 0 12px 30px rgba(0,0,0,.3);
    }
    table {
        color: #fff;
    }
    thead {
        background: rgba(255,255,255,.2);
    }
    .btn-add {
        background: #00ffbf;
        font-weight: bold;
        border: none;
        transition: .3s;
    }
    .btn-add:hover {
        background: #00d890;
        transform: scale(1.05);
    }
    a.action {
        padding: 6px 12px;
        border-radius: 10px;
        text-decoration: none;
        color: #fff;
        margin: 0 3px;
        font-weight: 500;
    }
    .edit { background: #ffc107; }
    .delete { background: #dc3545; }
</style>
</head>

<body>

<div class="glass">
    <h3 class="text-center mb-4 fw-bold">📂 Danh sách Category</h3>

    <div class="d-flex justify-content-between mb-3">
        <a href="${pageContext.request.contextPath}/user/category/add"
           class="btn btn-add">➕ Thêm Category</a>

        <a href="${pageContext.request.contextPath}/logout"
           class="btn btn-light fw-bold">🚪 Đăng xuất</a>
    </div>

    <table class="table table-hover text-center align-middle">
        <thead>
            <tr>
                <th>ID</th>
                <th>Tên danh mục</th>
                <th>Icons</th>
                <th>Thao tác</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach items="${categories}" var="c">
                <tr>
                    <td>${c.cateId}</td>
                    <td>${c.cateName}</td>
                    <td>${c.icons}</td>
                    <td>
                        <a class="action edit"
                           href="${pageContext.request.contextPath}/user/category/edit?id=${c.cateId}">
                            ✏️ Sửa
                        </a>

                        <a class="action delete"
                           href="${pageContext.request.contextPath}/user/category/delete?id=${c.cateId}"
                           onclick="return confirm('Bạn chắc chắn muốn xóa?')">
                            🗑 Xóa
                        </a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
</div>

</body>
</html>
