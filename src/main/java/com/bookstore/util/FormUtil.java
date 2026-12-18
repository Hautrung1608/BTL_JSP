package com.bookstore.util;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;

/** Hàm tiện ích đọc tham số form. */
public final class FormUtil {
    private FormUtil() {}

    public static String str(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        return (v == null || v.isBlank()) ? null : v.trim();
    }

    /** Trả về null nếu rỗng; ném NumberFormatException nếu sai định dạng. */
    public static Integer integer(HttpServletRequest req, String name) {
        String v = str(req, name);
        return v == null ? null : Integer.valueOf(v);
    }

    public static BigDecimal decimal(HttpServletRequest req, String name) {
        String v = str(req, name);
        return v == null ? null : new BigDecimal(v);
    }

    /** Lưu thông báo vào session để hiển thị sau khi redirect. */
    public static void flash(HttpServletRequest req, String type, String message) {
        req.getSession().setAttribute("flashType", type);
        req.getSession().setAttribute("flashMsg", message);
    }
}
