package org.example.Service;

import  org.example.model.LoaiSanPham;
import java.util.ArrayList;
import java.util.List;

public class LoaiSanPhamService {
    private List<LoaiSanPham> dsLoai = new ArrayList<>();

    public void themLoai(LoaiSanPham l) { dsLoai.add(l); }
    public List<LoaiSanPham> layTatCaLoai() { return dsLoai; }

}
