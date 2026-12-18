package com.bookstore.model;

/** Bảng tac_gia */
public class Author {
    private int id;
    private String ten;
    private String quocTich;
    private Integer namSinh;

    public Author() {}

    public Author(int id, String ten, String quocTich, Integer namSinh) {
        this.id = id;
        this.ten = ten;
        this.quocTich = quocTich;
        this.namSinh = namSinh;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTen() { return ten; }
    public void setTen(String ten) { this.ten = ten; }
    public String getQuocTich() { return quocTich; }
    public void setQuocTich(String quocTich) { this.quocTich = quocTich; }
    public Integer getNamSinh() { return namSinh; }
    public void setNamSinh(Integer namSinh) { this.namSinh = namSinh; }
}
