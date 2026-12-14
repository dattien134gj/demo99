package com.example.demo9;

import java.util.ArrayList;
import java.util.List;

public class SinhVienServices {
private List<SinhVien> list = new ArrayList<>();
    public boolean themSV(SinhVien svMoi) {
        list.add(svMoi);
        return true;
    }

    public boolean suaSV(SinhVien svMoi) {
        if(svMoi == null){
            throw  new IllegalArgumentException(" ko HL");
        }
        if(svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty()
        || svMoi.getTenSV() == null || svMoi.getTenSV().trim().isEmpty()
                || svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()
        ){
            throw  new IllegalArgumentException(" ko HL");
        }
        if(svMoi.getDiemTrungBinh() < 0.0f || svMoi.getDiemTrungBinh() > 10.0f){
            throw  new IllegalArgumentException(" ko HL");
        }
        for (SinhVien sv : list){
            if (sv.getMaSV().equals(svMoi.getMaSV())){
                sv.setChuyenNganh(svMoi.getChuyenNganh());
                sv.setDiemTrungBinh(svMoi.getDiemTrungBinh());
                sv.setKyHoc(svMoi.getKyHoc());
                sv.setTenSV(svMoi.getTenSV());
                sv.setTuoi(svMoi.getTuoi());
                return true;
            }
        }
        return false;
    }
}
