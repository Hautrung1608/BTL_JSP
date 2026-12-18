package com.bookstore.controller;

import com.bookstore.dao.AuthorDAO;
import com.bookstore.dao.BookDAO;
import com.bookstore.dao.CategoryDAO;
import com.bookstore.model.Book;
import com.bookstore.util.FormUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

/**
 * GET  /sach                    -> danh sách + tìm kiếm (q, giaTu, giaDen)
 * GET  /sach?action=new         -> form thêm
 * GET  /sach?action=edit&id=    -> form sửa
 * POST /sach action=save        -> thêm / cập nhật
 * POST /sach action=delete&id=  -> xóa
 */
@WebServlet("/sach")
public class BookServlet extends HttpServlet {
    private final BookDAO bookDAO = new BookDAO();
    private final AuthorDAO authorDAO = new AuthorDAO();
    private final CategoryDAO categoryDAO = new CategoryDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("new".equals(action)) {
                showForm(req, resp, new Book());
            } else if ("edit".equals(action)) {
                Book b = bookDAO.findById(Integer.parseInt(req.getParameter("id")));
                if (b == null) {
                    FormUtil.flash(req, "error", "Không tìm thấy sách.");
                    resp.sendRedirect(req.getContextPath() + "/sach");
                    return;
                }
                showForm(req, resp, b);
            } else {
                list(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void list(HttpServletRequest req, HttpServletResponse resp) throws SQLException, ServletException, IOException {
        String q = FormUtil.str(req, "q");
        BigDecimal giaTu = null, giaDen = null;
        try {
            giaTu = FormUtil.decimal(req, "giaTu");
            giaDen = FormUtil.decimal(req, "giaDen");
        } catch (NumberFormatException e) {
            req.setAttribute("searchError", "Giá phải là số.");
        }
        boolean searching = q != null || giaTu != null || giaDen != null;
        req.setAttribute("books", searching ? bookDAO.search(q, giaTu, giaDen) : bookDAO.findAll());
        req.setAttribute("searching", searching);
        req.getRequestDispatcher("/WEB-INF/views/book-list.jsp").forward(req, resp);
    }

    private void showForm(HttpServletRequest req, HttpServletResponse resp, Book b) throws SQLException, ServletException, IOException {
        req.setAttribute("book", b);
        req.setAttribute("authors", authorDAO.findAll());
        req.setAttribute("categories", categoryDAO.findAll());
        req.getRequestDispatcher("/WEB-INF/views/book-form.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        try {
            if ("delete".equals(action)) {
                bookDAO.delete(Integer.parseInt(req.getParameter("id")));
                FormUtil.flash(req, "success", "Đã xóa sách.");
                resp.sendRedirect(req.getContextPath() + "/sach");
                return;
            }

            // save (insert / update)
            Book b = new Book();
            Integer id = FormUtil.integer(req, "id");
            b.setTieuDe(FormUtil.str(req, "tieuDe"));
            try {
                b.setGia(FormUtil.decimal(req, "gia"));
                Integer sl = FormUtil.integer(req, "soLuong");
                b.setSoLuong(sl == null ? 0 : sl);
                b.setNamXuatBan(FormUtil.integer(req, "namXuatBan"));
                b.setTacGiaId(FormUtil.integer(req, "tacGiaId"));
                b.setTheLoaiId(FormUtil.integer(req, "theLoaiId"));
            } catch (NumberFormatException e) {
                req.setAttribute("error", "Giá, số lượng, năm xuất bản phải là số.");
            }
            if (id != null) b.setId(id);

            if (req.getAttribute("error") == null) {
                if (b.getTieuDe() == null) req.setAttribute("error", "Tiêu đề không được để trống.");
                else if (b.getGia() == null || b.getGia().signum() < 0) req.setAttribute("error", "Giá phải >= 0.");
                else if (b.getSoLuong() < 0) req.setAttribute("error", "Số lượng phải >= 0.");
            }
            if (req.getAttribute("error") != null) {
                showForm(req, resp, b);
                return;
            }

            if (id == null) {
                bookDAO.insert(b);
                FormUtil.flash(req, "success", "Đã thêm sách mới.");
            } else {
                bookDAO.update(b);
                FormUtil.flash(req, "success", "Đã cập nhật sách.");
            }
            resp.sendRedirect(req.getContextPath() + "/sach");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
