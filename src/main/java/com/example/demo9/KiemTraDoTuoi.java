package com.example.demo9;

public class




KiemTraDoTuoi {
    public boolean checkTuoi(int tuoi){
        if( tuoi < 18 || tuoi > 60){
            throw  new IllegalArgumentException("ko HL");
        }
    return true;
    }





}
