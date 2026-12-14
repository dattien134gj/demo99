package com.example.demo9;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServicesTest {
private SinhVienServices services;

@BeforeEach
    void setUp(){
    services = new SinhVienServices();
    services.themSV(new SinhVien("SV01" , "DAT" , 20 , 8.5f ,5 ,"IT"));
}

// Test điểm trung bình trong khoảng hợp lệ (0.0 - 10.0) - ít nhất 5 unit tests
@Test
public void HL_diemTrungBinh_0_0(){
    SinhVien svMoi = new SinhVien("SV01" , "DAT" , 20 , 0.0f ,5 ,"IT");
    assertTrue(services.suaSV(svMoi));
}

@Test
public void HL_diemTrungBinh_0_1(){
    SinhVien svMoi = new SinhVien("SV01" , "DAT" , 20 , 0.1f ,5 ,"IT");
    assertTrue(services.suaSV(svMoi));
}

@Test
public void HL_diemTrungBinh_5_0(){
    SinhVien svMoi = new SinhVien("SV01" , "DAT" , 20 , 5.0f ,5 ,"IT");
    assertTrue(services.suaSV(svMoi));
}

@Test
public void HL_diemTrungBinh_9_9(){
    SinhVien svMoi = new SinhVien("SV01" , "DAT" , 20 , 9.9f ,5 ,"IT");
    assertTrue(services.suaSV(svMoi));
}

@Test
public void HL_diemTrungBinh_10_0(){
    SinhVien svMoi = new SinhVien("SV01" , "DAT" , 20 , 10.0f ,5 ,"IT");
    assertTrue(services.suaSV(svMoi));
}

// Test điểm trung bình ngoài khoảng (< 0.0 hoặc > 10.0)
@Test
public void KHL_diemTrungBinh_am(){
    SinhVien svMoi = new SinhVien("SV01" , "DAT" , 20 , -0.1f ,5 ,"IT");
    assertThrows(IllegalArgumentException.class, () -> {services.suaSV(svMoi);});
}

@Test
public void KHL_diemTrungBinh_lon_hon_10(){
    SinhVien svMoi = new SinhVien("SV01" , "DAT" , 20 , 10.1f ,5 ,"IT");
    assertThrows(IllegalArgumentException.class, () -> {services.suaSV(svMoi);});
}

// Test các trường không hợp lệ
@Test
public void KHL_maTRong(){
    SinhVien svMoi = new SinhVien("" , "DAT" , 20 , 5.0f ,5 ,"IT");
    assertThrows(IllegalArgumentException.class, () -> {services.suaSV(svMoi);});
}

@Test
public void KHL_tenTRong(){
    SinhVien svMoi = new SinhVien("SV01" , "" , 20 , 5.0f ,5 ,"IT");
    assertThrows(IllegalArgumentException.class, () -> {services.suaSV(svMoi);});
}

@Test
public void KHL_chuyennganhTRong(){
    SinhVien svMoi = new SinhVien("SV01" , "DAT" , 20 , 5.0f ,5 ,"");
    assertThrows(IllegalArgumentException.class, () -> {services.suaSV(svMoi);});
}

}