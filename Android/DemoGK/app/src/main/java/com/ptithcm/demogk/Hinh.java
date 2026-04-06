package com.ptithcm.demogk;

public class Hinh {
    private int hinh;
    private String ten;

    public Hinh(int hinh, String ten) {
        this.hinh = hinh;
        this.ten = ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getTen() {
        return ten;
    }

    public int getHinh() {
        return hinh;
    }

    public void setHinh(int hinh) {
        this.hinh = hinh;
    }
}
