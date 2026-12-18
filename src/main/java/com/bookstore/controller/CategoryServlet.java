package com.bookstore.controller;

import com.bookstore.dao.CategoryDAO;
import com.bookstore.model.Category;
import com.bookstore.util.FormUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

/** CRUD bảng the_loai: /the-loai */
@WebServlet("/the-loai")
public class CategoryServlet extends HttpServlet {
    private final CategoryDAO dao = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("new".equals(action)) {
                showForm(req, resp, new Category());
            } else if ("edit".equals(action)) {
                Category t = dao.findById(Integer.parseInt(req.getParameter("id")));
                if (t == null) {
                    FormUtil.flash(req, "error", "Không tìm thấy thể loại.");
                    resp.sendRedirect(req.getContextPath() + "/the-loai");
                    return;
                }
                showForm(req, resp, t);
            } else {
                req.setAttribute("categories", dao.findAll());
                req.getRequestDispatcher("/WEB-INF/views/category-list.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Category t) throws ServletException, IOException {
        req.setAttribute("category", t);
        req.getRequestDispatcher("/WEB-INF/views/category-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("delete".equals(action)) {
                try {
                    dao.delete(Integer.parseInt(req.getParameter("id")));
                    FormUtil.flash(req, "success", "Đã xóa thể loại.");
                } catch (SQLIntegrityConstraintViolationException e) {
                    FormUtil.flash(req, "error", "Không thể xóa: thể loại này đang có sách.");
                }
                resp.sendRedirect(req.getContextPath() + "/the-loai");
                return;
            }

            Category t = new Category();
            Integer id = FormUtil.integer(req, "id");
            if (id != null) t.setId(id);
            t.setTen(FormUtil.str(req, "ten"));
            t.setMoTa(FormUtil.str(req, "moTa"));
            if (t.getTen() == null) {
                req.setAttribute("error", "Tên thể loại không được để trống.");
                showForm(req, resp, t);
                return;
            }

            if (id == null) {
                dao.insert(t);
                FormUtil.flash(req, "success", "Đã thêm thể loại.");
            } else {
                dao.update(t);
                FormUtil.flash(req, "success", "Đã cập nhật thể loại.");
            }
            resp.sendRedirect(req.getContextPath() + "/the-loai");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
