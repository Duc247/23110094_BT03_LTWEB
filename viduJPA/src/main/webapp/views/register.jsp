<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Đăng ký</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap" rel="stylesheet">

<style>
    body {
        font-family: 'Poppins', sans-serif;
        background: linear-gradient(135deg, #4b79a1, #283e51);
        height: 100vh;
        display: flex;
        justify-content: center;
        align-items: center;
    }
    .box {
        width: 380px;
        background: rgba(255, 255, 255, .12);
        backdrop-filter: blur(10px);
        border-radius: 20px;
        padding: 40px;
        color: #fff;
        box-shadow: 0px 15px 40px rgba(0, 0, 0, .3);
        animation: fadeIn .8s ease-in-out;
    }
    @keyframes fadeIn {
        from { opacity:0; transform:translateY(40px);}
        to { opacity:1; transform:translateY(0);}
    }
    .btn-submit {
        font-weight: 600;
        background: #00d2ff;
        border: none;
        transition:.3s;
    }
    .btn-submit:hover {
        background:#3a7bd5;
        transform:scale(1.03);
    }
    a { color:#00d2ff; text-decoration:none; }
</style>
</head>
<body>

<div class="box">
    <h3 class="text-center fw-bold mb-3">Đăng ký tài khoản</h3>

    <% String alert = (String) request.getAttribute("alert"); %>
    <% if(alert != null) { %>
        <div class="alert alert-danger text-center"><%= alert %></div>
    <% } %>

    <form action="${pageContext.request.contextPath}/register" method="post">

        <div class="mb-3">
            <label class="form-label">Tài khoản</label>
            <input type="text" name="username" class="form-control" placeholder="Nhập tài khoản...">
        </div>

        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" name="email" class="form-control" placeholder="Nhập email...">
        </div>

        <div class="mb-3">
            <label class="form-label">Số điện thoại</label>
            <input type="text" name="phone" class="form-control" placeholder="Nhập số điện thoại...">
        </div>

        <div class="mb-3">
            <label class="form-label">Mật khẩu</label>
            <input type="password" name="password" class="form-control" placeholder="Nhập mật khẩu...">
        </div>

        <button type="submit" class="btn btn-submit w-100 py-2 rounded-pill mt-2">Đăng ký</button>

        <div class="text-center mt-3">
            <a href="${pageContext.request.contextPath}/login">⬅ Đăng nhập</a>
        </div>

    </form>
</div>

</body>
</html>
