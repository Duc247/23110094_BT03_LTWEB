package vn.iotstar.controller.manager;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import vn.iotstar.entity.Category;
import vn.iotstar.service.CategoryService;
import vn.iotstar.service.Impl.CategoryServiceImpl;


@WebServlet("/manager/category/edit")

public class EditController extends HttpServlet {
	 private static final long serialVersionUID = 1L;
	    private CategoryService service = new CategoryServiceImpl();

	    @Override
	    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        int id = Integer.parseInt(req.getParameter("id"));
	        Category cate = service.findById(id);

	        req.setAttribute("cate", cate);
	        req.getRequestDispatcher("/views/admin/category-edit.jsp").forward(req, resp);
	    }

	    @Override
	    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        int id = Integer.parseInt(req.getParameter("id"));
	        String name = req.getParameter("cateName");
	        String icons = req.getParameter("icons");

	        Category cate = service.findById(id);
	        cate.setCateName(name);
	        cate.setIcons(icons);

	        service.update(cate);

	        resp.sendRedirect(req.getContextPath() + "/manager/home");
	    }
}
