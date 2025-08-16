package org.example.model;

public class LoaiSanPham {
    private int id;
    private String tenLoai;

    public LoaiSanPham(int id, String tenLoai) {
        this.id = id;
        this.tenLoai = tenLoai;
    }

    public int getId() { return id; }
    public String getTenLoai() { return tenLoai; }
    public void setTenLoai(String tenLoai) { this.tenLoai = tenLoai; }

    @Override
    public String toString(){
        return "loại sản phẩm{id =" + id + " , tên = ' " + tenLoai + " '} ";
    }

}
