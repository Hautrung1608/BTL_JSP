package com.bookstore.model;

import java.math.BigDecimal;

/** Bảng sach (kèm tên tác giả / thể loại khi JOIN để hiển thị) */
public class Book {
    private int id;
    private String tieuDe;
    private BigDecimal gia;
    private int soLuong;
    private Integer namXuatBan;
    private Integer tacGiaId;
    private Integer theLoaiId;
    private String tenTacGia;
    private String tenTheLoai;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTieuDe() { return tieuDe; }
    public void setTieuDe(String tieuDe) { this.tieuDe = tieuDe; }
    public BigDecimal getGia() { return gia; }
    public void setGia(BigDecimal gia) { this.gia = gia; }
    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }
    public Integer getNamXuatBan() { return namXuatBan; }
    public void setNamXuatBan(Integer namXuatBan) { this.namXuatBan = namXuatBan; }
    public Integer getTacGiaId() { return tacGiaId; }
    public void setTacGiaId(Integer tacGiaId) { this.tacGiaId = tacGiaId; }
    public Integer getTheLoaiId() { return theLoaiId; }
    public void setTheLoaiId(Integer theLoaiId) { this.theLoaiId = theLoaiId; }
    public String getTenTacGia() { return tenTacGia; }
    public void setTenTacGia(String tenTacGia) { this.tenTacGia = tenTacGia; }
    public String getTenTheLoai() { return tenTheLoai; }
    public void setTenTheLoai(String tenTheLoai) { this.tenTheLoai = tenTheLoai; }
}
