package org.example.model;

public class Sanpham {
    private int id;
    private String ten;
    private double gia;
    private String size;
    private LoaiSanPham loai;

    public Sanpham(int id, String ten, double gia, String size, LoaiSanPham loai) {
        this.id = id;
        this.ten = ten;
        this.gia = gia;
        this.size = size;
        this.loai = loai;
    }

    public int getId() { return id; }
    public String getTen() { return ten; }
    public double getGia() { return gia; }
    public String getSize() { return size; }
    public LoaiSanPham getLoai() { return loai; }

    public void setTen(String ten) { this.ten = ten; }
    public void setGia(double gia) { this.gia = gia; }
    public void setSize(String size) { this.size = size; }
    public void setLoai(LoaiSanPham loai) { this.loai = loai; }

    @Override
    public String toString() {
        return "Sản phẩm{id=" + id + ", tên='" + ten + "', giá=" + gia +
                ", size='" + size + "', loại=" + loai.getTenLoai() + "}";
    }

}
