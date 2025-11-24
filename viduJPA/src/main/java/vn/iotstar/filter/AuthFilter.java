package vn.iotstar.filter;

import java.io.IOException;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;

import vn.iotstar.entity.User;
import vn.iotstar.util.Constant;

@WebFilter("/*")
public class AuthFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String path = req.getRequestURI();
        HttpSession session = req.getSession(false);
        User user = (session != null) ? (User) session.getAttribute(Constant.SESSION_LOGIN) : null;

        // Cho phép public URLs
        if (path.startsWith(req.getContextPath() + "/login")
                || path.startsWith(req.getContextPath() + "/register")
                || path.startsWith(req.getContextPath() + "/reset-password")
                || path.contains("views")) {
            chain.doFilter(request, response);
            return;
        }

        // Chưa login => Redirect
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        int role = user.getRoleid();

        // Kiểm soát phân quyền URL
        if (path.contains("/admin") && role != 3) {
            resp.sendRedirect(req.getContextPath() + "/waiting");
            return;
        }

        if (path.contains("/manager") && role != 2) {
            resp.sendRedirect(req.getContextPath() + "/waiting");
            return;
        }

        if (path.contains("/user") && role != 1) {
            resp.sendRedirect(req.getContextPath() + "/waiting");
            return;
        }

        chain.doFilter(request, response);
    }
}
