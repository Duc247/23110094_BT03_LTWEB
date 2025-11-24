package vn.iotstar.controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import vn.iotstar.util.Constant;

@WebServlet(urlPatterns = "/logout")
public class LogoutController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {

		// Xóa session đăng nhập
		HttpSession session = req.getSession(false);
		if (session != null) {
			session.removeAttribute(Constant.SESSION_LOGIN);
			session.invalidate();
		}

		// Xóa cookie Remember Me nếu có
		Cookie cookie = new Cookie(Constant.COOKIE_REMEMBER, null);
		cookie.setMaxAge(0);
		resp.addCookie(cookie);

		// Điều hướng về Login
		resp.sendRedirect(req.getContextPath() + "/login");
	}
}
