package com.ptithcm.demogridviewnangcao.model;

import java.io.Serializable;

public class HinhAnh implements Serializable {
    private int hinh;
    private String ten;

    public HinhAnh() {
    }

    public HinhAnh(int hinh, String ten) {
        this.hinh = hinh;
        this.ten = ten;
    }

    public int getHinh() {
        return hinh;
    }

    public String getTen() {
        return ten;
    }

    public void setHinh(int hinh) {
        this.hinh = hinh;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }
}
