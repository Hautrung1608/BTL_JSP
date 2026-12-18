package com.bookstore.dao;

import com.bookstore.model.Book;
import com.bookstore.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    private static final String SELECT_JOIN =
            "SELECT s.*, tg.ten AS ten_tac_gia, tl.ten AS ten_the_loai " +
            "FROM sach s " +
            "LEFT JOIN tac_gia tg ON s.tac_gia_id = tg.id " +
            "LEFT JOIN the_loai tl ON s.the_loai_id = tl.id ";

    /** Hiển thị toàn bộ sách */
    public List<Book> findAll() throws SQLException {
        return search(null, null, null);
    }

    /**
     * Tìm kiếm sách theo tiêu đề (chứa chuỗi) và/hoặc khoảng giá.
     * Tham số null/rỗng sẽ được bỏ qua.
     */
    public List<Book> search(String tieuDe, BigDecimal giaTu, BigDecimal giaDen) throws SQLException {
        StringBuilder sql = new StringBuilder(SELECT_JOIN).append("WHERE 1 = 1 ");
        List<Object> params = new ArrayList<>();
        if (tieuDe != null && !tieuDe.isBlank()) {
            sql.append("AND s.tieu_de LIKE ? ");
            params.add("%" + tieuDe.trim() + "%");
        }
        if (giaTu != null) {
            sql.append("AND s.gia >= ? ");
            params.add(giaTu);
        }
        if (giaDen != null) {
            sql.append("AND s.gia <= ? ");
            params.add(giaDen);
        }
        sql.append("ORDER BY s.id");

        List<Book> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) ps.setObject(i + 1, params.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        }
        return list;
    }

    public Book findById(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(SELECT_JOIN + "WHERE s.id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public void insert(Book b) throws SQLException {
        String sql = "INSERT INTO sach (tieu_de, gia, so_luong, nam_xuat_ban, tac_gia_id, the_loai_id) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            fill(ps, b);
            ps.executeUpdate();
        }
    }

    public void update(Book b) throws SQLException {
        String sql = "UPDATE sach SET tieu_de = ?, gia = ?, so_luong = ?, nam_xuat_ban = ?, " +
                     "tac_gia_id = ?, the_loai_id = ? WHERE id = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            fill(ps, b);
            ps.setInt(7, b.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM sach WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private void fill(PreparedStatement ps, Book b) throws SQLException {
        ps.setString(1, b.getTieuDe());
        ps.setBigDecimal(2, b.getGia());
        ps.setInt(3, b.getSoLuong());
        setNullableInt(ps, 4, b.getNamXuatBan());
        setNullableInt(ps, 5, b.getTacGiaId());
        setNullableInt(ps, 6, b.getTheLoaiId());
    }

    private static void setNullableInt(PreparedStatement ps, int idx, Integer v) throws SQLException {
        if (v == null) ps.setNull(idx, Types.INTEGER);
        else ps.setInt(idx, v);
    }

    private Book map(ResultSet rs) throws SQLException {
        Book b = new Book();
        b.setId(rs.getInt("id"));
        b.setTieuDe(rs.getString("tieu_de"));
        b.setGia(rs.getBigDecimal("gia"));
        b.setSoLuong(rs.getInt("so_luong"));
        b.setNamXuatBan((Integer) rs.getObject("nam_xuat_ban"));
        b.setTacGiaId((Integer) rs.getObject("tac_gia_id"));
        b.setTheLoaiId((Integer) rs.getObject("the_loai_id"));
        b.setTenTacGia(rs.getString("ten_tac_gia"));
        b.setTenTheLoai(rs.getString("ten_the_loai"));
        return b;
    }
}
