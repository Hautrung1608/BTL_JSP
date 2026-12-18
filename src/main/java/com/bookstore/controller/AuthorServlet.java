package com.bookstore.controller;

import com.bookstore.dao.AuthorDAO;
import com.bookstore.model.Author;
import com.bookstore.util.FormUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

/** CRUD bảng tac_gia: /tac-gia */
@WebServlet("/tac-gia")
public class AuthorServlet extends HttpServlet {
    private final AuthorDAO dao = new AuthorDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("new".equals(action)) {
                showForm(req, resp, new Author());
            } else if ("edit".equals(action)) {
                Author a = dao.findById(Integer.parseInt(req.getParameter("id")));
                if (a == null) {
                    FormUtil.flash(req, "error", "Không tìm thấy tác giả.");
                    resp.sendRedirect(req.getContextPath() + "/tac-gia");
                    return;
                }
                showForm(req, resp, a);
            } else {
                req.setAttribute("authors", dao.findAll());
                req.getRequestDispatcher("/WEB-INF/views/author-list.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Author a) throws ServletException, IOException {
        req.setAttribute("author", a);
        req.getRequestDispatcher("/WEB-INF/views/author-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("delete".equals(action)) {
                try {
                    dao.delete(Integer.parseInt(req.getParameter("id")));
                    FormUtil.flash(req, "success", "Đã xóa tác giả.");
                } catch (SQLIntegrityConstraintViolationException e) {
                    FormUtil.flash(req, "error", "Không thể xóa: tác giả này đang có sách.");
                }
                resp.sendRedirect(req.getContextPath() + "/tac-gia");
                return;
            }

            Author a = new Author();
            Integer id = FormUtil.integer(req, "id");
            if (id != null) a.setId(id);
            a.setTen(FormUtil.str(req, "ten"));
            a.setQuocTich(FormUtil.str(req, "quocTich"));
            try {
                a.setNamSinh(FormUtil.integer(req, "namSinh"));
            } catch (NumberFormatException e) {
                req.setAttribute("error", "Năm sinh phải là số.");
            }
            if (req.getAttribute("error") == null && a.getTen() == null) {
                req.setAttribute("error", "Tên tác giả không được để trống.");
            }
            if (req.getAttribute("error") != null) {
                showForm(req, resp, a);
                return;
            }

            if (id == null) {
                dao.insert(a);
                FormUtil.flash(req, "success", "Đã thêm tác giả.");
            } else {
                dao.update(a);
                FormUtil.flash(req, "success", "Đã cập nhật tác giả.");
            }
            resp.sendRedirect(req.getContextPath() + "/tac-gia");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
