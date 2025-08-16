package org.example.Service;


import org.example.model.Sanpham;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {

    private List<Sanpham> dsSanPham = new ArrayList<>();

    public void themSanPham(Sanpham sp) { dsSanPham.add(sp); }

    public void capNhatSanPham(int id, Sanpham spMoi) {
        for (int i = 0; i < dsSanPham.size(); i++) {
            if (dsSanPham.get(i).getId() == id) {
                dsSanPham.set(i, spMoi);
                return;
            }
        }
    }

    public void xoaSanPham(int id) {
        dsSanPham.removeIf(sp -> sp.getId() == id);
    }

    public List<Sanpham> layTatCaSanPham() { return dsSanPham; }
}
