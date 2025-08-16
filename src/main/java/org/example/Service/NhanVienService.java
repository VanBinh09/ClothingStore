package org.example.Service;

import java.util.ArrayList;
import java.util.List;
import org.example.model.Nhanvien;

public class NhanVienService {
    private List<Nhanvien> dsNhanVien = new ArrayList<>();

    public void dangKy(Nhanvien nv) { dsNhanVien.add(nv); }

    public Nhanvien dangNhap(String user, String pass) {
        for (Nhanvien nv : dsNhanVien) {
            if (nv.getUsername().equals(user) && nv.getPassword().equals(pass)) {
                return nv;
            }
        }
        return null;
    }
}
