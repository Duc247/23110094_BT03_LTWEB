package vn.iotstar.controller.admin;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import vn.iotstar.entity.Category;
import vn.iotstar.entity.User;
import vn.iotstar.service.CategoryService;
import vn.iotstar.service.Impl.CategoryServiceImpl;
import vn.iotstar.util.Constant;

@WebServlet("/admin/category/add")
public class AddCategoryController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private CategoryService service = new CategoryServiceImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/views/admin/category-add.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("cateName");
        String icons = req.getParameter("icons");
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute(Constant.SESSION_LOGIN);

        if (name == null || name.trim().isEmpty()) {
            req.setAttribute("alert", "Tên danh mục không được trống!");
            req.getRequestDispatcher("/views/admin/category-add.jsp").forward(req, resp);
            return;
        }

        Category cate = new Category();
        cate.setCateName(name);
        cate.setIcons(icons);
        cate.setUser(user);

        service.insert(cate);

        resp.sendRedirect(req.getContextPath() + "/admin/home");
    }
}
