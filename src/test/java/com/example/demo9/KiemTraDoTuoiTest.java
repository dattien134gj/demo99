package com.example.demo9;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemTraDoTuoiTest {
private KiemTraDoTuoi kiemTraDoTuoi;
@BeforeEach
void setUp(){
    kiemTraDoTuoi = new KiemTraDoTuoi();
}
@Test
    public void HL_bien18(){
    assertTrue(kiemTraDoTuoi.checkTuoi(18));
}
    @Test
    public void HL_bien19(){
        assertTrue(kiemTraDoTuoi.checkTuoi(19));
    }
    @Test
    public void HL_bien60(){
        assertTrue(kiemTraDoTuoi.checkTuoi(60));
    }
    @Test
    public void HL_bien59(){
        assertTrue(kiemTraDoTuoi.checkTuoi(59));
    }
    @Test
    public void KHL_bien17(){
    assertThrows(IllegalArgumentException.class, ()-> kiemTraDoTuoi.checkTuoi(17));
    }

    @Test
    public void KHL_bien61(){
        assertThrows(IllegalArgumentException.class, ()-> kiemTraDoTuoi.checkTuoi(61));
    }
}