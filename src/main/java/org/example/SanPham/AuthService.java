package org.example.SanPham;

import org.example.Service.NhanVienService;
import org.example.model.Nhanvien;

import java.util.Scanner;

public class AuthService {

    private NhanVienService nhanVienService;

    public AuthService(NhanVienService nhanVienService) {
        this.nhanVienService = nhanVienService;
    }

    public Nhanvien dangKy(Scanner sc) {
        System.out.print("Nhập tài khoản: ");
        String user = sc.nextLine();
        System.out.print("Nhập mật khẩu: ");
        String pass = sc.nextLine();
        System.out.print("Nhập vai trò (admin/user): ");
        String role = sc.nextLine();

        Nhanvien nv = new Nhanvien(user, pass, role);
        nhanVienService.dangKy(nv);
        System.out.println("Đăng ký thành công!");
        return nv;
    }

    public Nhanvien dangNhap(Scanner sc) {
        System.out.print("Nhập tài khoản: ");
        String user = sc.nextLine();
        System.out.print("Nhập mật khẩu: ");
        String pass = sc.nextLine();

        Nhanvien nv = nhanVienService.dangNhap(user, pass);
        if (nv != null) {
            System.out.println("Đăng nhập thành công với vai trò: " + nv.getRole());
        } else {
            System.out.println("Sai tài khoản hoặc mật khẩu!");
        }
        return nv;
    }
}
