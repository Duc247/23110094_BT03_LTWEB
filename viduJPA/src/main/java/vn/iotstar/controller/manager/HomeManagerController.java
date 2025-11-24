package vn.iotstar.controller.manager;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import vn.iotstar.entity.User;
import vn.iotstar.entity.Category;
import vn.iotstar.service.CategoryService;
import vn.iotstar.service.Impl.CategoryServiceImpl;
import vn.iotstar.util.Constant;

@WebServlet("/manager/home")
public class HomeManagerController extends HttpServlet {

	private static final long serialVersionUID = 1L;
	private CategoryService cateService = new CategoryServiceImpl();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		User user = (User) session.getAttribute(Constant.SESSION_LOGIN);

		List<Category> list = cateService.getCategoriesByRole(user);
		req.setAttribute("categories", list);

		req.getRequestDispatcher("/views/manager/home.jsp").forward(req, resp);
	}
}
