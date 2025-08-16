package org.example;

import org.example.model.*;
import org.example.SanPham.*;
import  org.example.Service.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        NhanVienService nhanVienService = new NhanVienService();
        AuthService authService = new AuthService(nhanVienService);

        LoaiSanPhamService loaiService = new LoaiSanPhamService();
        SanPhamService spService = new SanPhamService();

        Nhanvien currentUser = null;

        while (true) {
            System.out.println("===== QUẢN LÝ SHOP QUẦN ÁO =====");
            if (currentUser == null) {
                System.out.println("1. Đăng ký");
                System.out.println("2. Đăng nhập");
                System.out.println("0. Thoát");
                System.out.print("Chọn: ");
                int choice = Integer.parseInt(sc.nextLine());

                if (choice == 1) {
                    currentUser = authService.dangKy(sc);
                } else if (choice == 2) {
                    currentUser = authService.dangNhap(sc);
                } else {
                    break;
                }
            } else {
                if (currentUser.getRole().equals("admin")) {
                    System.out.println("1. Thêm loại sản phẩm");
                    System.out.println("2. Xem loại sản phẩm");
                    System.out.println("3. Thêm sản phẩm");
                    System.out.println("4. Xem sản phẩm");
                    System.out.println("5. Sửa sản phẩm");
                    System.out.println("6. Xóa sản phẩm");
                    System.out.println("7. Đăng xuất");
                } else {
                    System.out.println("1. Xem loại sản phẩm");
                    System.out.println("2. Xem sản phẩm");
                    System.out.println("3. Đăng xuất");
                }

                System.out.print("Chọn: ");
                int c = Integer.parseInt(sc.nextLine());

                if (currentUser.getRole().equals("admin")) {
                    switch (c) {
                        case 1:
                            System.out.print("Nhập ID loại: ");
                            int cid = Integer.parseInt(sc.nextLine());
                            System.out.print("Nhập tên loại: ");
                            String cname = sc.nextLine();
                            loaiService.themLoai(new LoaiSanPham(cid, cname));
                            break;
                        case 2:
                            for (LoaiSanPham cat : loaiService.layTatCaLoai()) {
                                System.out.println(cat);
                            }
                            break;
                        case 3:
                            System.out.print("ID SP: ");
                            int pid = Integer.parseInt(sc.nextLine());
                            System.out.print("Tên SP: ");
                            String pname = sc.nextLine();
                            System.out.print("Giá: ");
                            double price = Double.parseDouble(sc.nextLine());
                            System.out.print("Size: ");
                            String size = sc.nextLine();
                            System.out.print("ID loại: ");
                            int pcid = Integer.parseInt(sc.nextLine());

                            LoaiSanPham chosen = null;
                            for (LoaiSanPham cat : loaiService.layTatCaLoai()) {
                                if (cat.getId() == pcid) chosen = cat;
                            }
                            if (chosen != null) {
                                spService.themSanPham(new Sanpham(pid, pname, price, size, chosen));
                            } else {
                                System.out.println("Loại không tồn tại!");
                            }
                            break;
                        case 4:
                            for (Sanpham sp : spService.layTatCaSanPham()) {
                                System.out.println(sp);
                            }
                            break;
                        case 5:
                            System.out.print("Nhập ID SP cần sửa: ");
                            int upid = Integer.parseInt(sc.nextLine());
                            System.out.print("Tên mới: ");
                            String upname = sc.nextLine();
                            System.out.print("Giá mới: ");
                            double upprice = Double.parseDouble(sc.nextLine());
                            System.out.print("Size mới: ");
                            String upsize = sc.nextLine();
                            System.out.print("ID loại mới: ");
                            int upcid = Integer.parseInt(sc.nextLine());

                            LoaiSanPham upCat = null;
                            for (LoaiSanPham cat : loaiService.layTatCaLoai()) {
                                if (cat.getId() == upcid) upCat = cat;
                            }
                            if (upCat != null) {
                                spService.capNhatSanPham(upid, new Sanpham(upid, upname, upprice, upsize, upCat));
                            }
                            break;
                        case 6:
                            System.out.print("Nhập ID SP cần xóa: ");
                            int delId = Integer.parseInt(sc.nextLine());
                            spService.xoaSanPham(delId);
                            break;
                        case 7:
                            currentUser = null;
                            System.out.println("Đã đăng xuất!");
                            break;
                    }
                } else { // USER
                    switch (c) {
                        case 1:
                            for (LoaiSanPham cat : loaiService.layTatCaLoai()) {
                                System.out.println(cat);
                            }
                            break;
                        case 2:
                            for (Sanpham sp : spService.layTatCaSanPham()) {
                                System.out.println(sp);
                            }
                            break;
                        case 3:
                            currentUser = null;
                            System.out.println("Đã đăng xuất!");
                            break;
                    }
                }
            }
        }
    }


}
