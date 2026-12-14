package com.example.demo9;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServicesTest {
private SinhVienServices services;

@BeforeEach
    void setUp(){
    services = new SinhVienServices();
    services.themSV(new SinhVien("SV01" , "DAT" , 17 , 8.5f ,5 ,"IT"));
}
@Test
    public void HL_bien1(){
    SinhVien svMoi = new SinhVien("SV01" , "DAT" , 17 , 1 ,5 ,"IT");
}
    @Test
    public void HL_bien2(){
        SinhVien svMoi = new SinhVien("SV01" , "DAT" , 17 , 2 ,5 ,"IT");
    }
    @Test
    public void HL_bien9(){
        SinhVien svMoi = new SinhVien("SV01" , "DAT" , 17 , 9 ,5 ,"IT");
    }
    @Test
    public void HL_bien10(){
        SinhVien svMoi = new SinhVien("SV01" , "DAT" , 17 , 10 ,5 ,"IT");
    }
    @Test
    public void HL_bien0(){
        SinhVien svMoi = new SinhVien("SV01" , "DAT" , 17 , 0 ,5 ,"IT");
    }
    @Test
    public void KHL_maTRong(){
        SinhVien svMoi = new SinhVien("" , "DAT" , 17 , 0 ,5 ,"IT");
        assertThrows(IllegalArgumentException.class, () -> {services.suaSV(svMoi);});
    }
    @Test
    public void KHL_tenTRong(){
        SinhVien svMoi = new SinhVien("SV01" , "" , 17 , 0 ,5 ,"IT");
        assertThrows(IllegalArgumentException.class, () -> {services.suaSV(svMoi);});
    }
    @Test
    public void KHL_chuyennganhTRong(){
        SinhVien svMoi = new SinhVien("SV01" , "DAT" , 17 , 0 ,5 ,"");
        assertThrows(IllegalArgumentException.class, () -> {services.suaSV(svMoi);});
    }

}