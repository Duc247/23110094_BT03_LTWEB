<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="vi">
<head>
<meta charset="UTF-8">
<title>Đăng nhập</title>

<!-- Bootstrap -->
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css"
	rel="stylesheet">

<!-- Google Font -->
<link
	href="https://fonts.googleapis.com/css2?family=Poppins:wght@300;400;600&display=swap"
	rel="stylesheet">

<style>
body {
	font-family: 'Poppins', sans-serif;
	background: linear-gradient(135deg, #4b79a1, #283e51);
	height: 100vh;
	display: flex;
	justify-content: center;
	align-items: center;
}

.login-box {
	width: 380px;
	background: rgba(255, 255, 255, .12);
	border-radius: 20px;
	backdrop-filter: blur(10px);
	padding: 40px;
	color: #fff;
	box-shadow: 0px 15px 40px rgba(0, 0, 0, .3);
	animation: fadeIn .8s ease-in-out;
}

@
keyframes fadeIn {from { opacity:0;
	transform: translateY(40px);
}

to {
	opacity: 1;
	transform: translateY(0);
}

}
input {
	padding: 10px;
	border-radius: 10px;
}

.btn-login {
	font-weight: 600;
	background: #00d2ff;
	border: none;
	transition: 0.3s;
}

.btn-login:hover {
	background: #3a7bd5;
	transform: scale(1.03);
}

.alert {
	border-radius: 10px;
}
</style>
</head>

<body>

	<div class="login-box">
		<h3 class="text-center fw-bold mb-4">Đăng nhập</h3>

		<% String alert = (String) request.getAttribute("alert"); %>
		<% if(alert != null) { %>
		<div class="alert alert-danger text-center"><%= alert %></div>
		<% } %>

		<form action="${pageContext.request.contextPath}/login" method="post">

			
			<div class="mb-3">
				<label class="form-label">Tài khoản</label> <input type="text"
					name="username" class="form-control"
					placeholder="Nhập tài khoản...">
			</div>

			<div class="mb-3">
				<label class="form-label">Mật khẩu</label> <input type="password"
					name="password" class="form-control" placeholder="Nhập mật khẩu...">
			</div>

			<div class="form-check mb-3">
				<input class="form-check-input" type="checkbox" name="remember"
					id="rb"> <label class="form-check-label" for="rb">Ghi
					nhớ đăng nhập</label>
			</div>

			<button type="submit" class="btn btn-login w-100 py-2 rounded-pill">
				🔐 Đăng nhập</button>

			<div class="text-center mt-3">
				<a href="${pageContext.request.contextPath}/reset-password">Quên
					mật khẩu?</a>
			</div>

			<div class="text-center mt-2">
				<span>Chưa có tài khoản? </span> <a
					href="${pageContext.request.contextPath}/register">Đăng ký ngay</a>
			</div>

		</form>
	</div>

</body>
</html>
