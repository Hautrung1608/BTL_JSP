package com.bookstore.dao;

import com.bookstore.model.Author;
import com.bookstore.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {

    public List<Author> findAll() throws SQLException {
        List<Author> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM tac_gia ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        }
        return list;
    }

    public Author findById(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM tac_gia WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? map(rs) : null;
            }
        }
    }

    public void insert(Author a) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "INSERT INTO tac_gia (ten, quoc_tich, nam_sinh) VALUES (?, ?, ?)")) {
            fill(ps, a);
            ps.executeUpdate();
        }
    }

    public void update(Author a) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                     "UPDATE tac_gia SET ten = ?, quoc_tich = ?, nam_sinh = ? WHERE id = ?")) {
            fill(ps, a);
            ps.setInt(4, a.getId());
            ps.executeUpdate();
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM tac_gia WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    private void fill(PreparedStatement ps, Author a) throws SQLException {
        ps.setString(1, a.getTen());
        ps.setString(2, a.getQuocTich());
        if (a.getNamSinh() == null) ps.setNull(3, Types.INTEGER);
        else ps.setInt(3, a.getNamSinh());
    }

    private Author map(ResultSet rs) throws SQLException {
        return new Author(rs.getInt("id"), rs.getString("ten"), rs.getString("quoc_tich"),
                (Integer) rs.getObject("nam_sinh"));
    }
}
