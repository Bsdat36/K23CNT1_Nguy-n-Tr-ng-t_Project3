package com.NTD.k23cnt1.dto;

import java.math.BigDecimal;

public class DonHangItemDTO {

    private String tenXe;
    private BigDecimal gia;
    private int soLuong;
    private BigDecimal thanhTien;

    public DonHangItemDTO() {}

    public DonHangItemDTO(String tenXe, BigDecimal gia, int soLuong) {
        this.tenXe = tenXe;
        this.gia = gia;
        this.soLuong = soLuong;
        this.thanhTien = gia.multiply(BigDecimal.valueOf(soLuong));
    }

    // getters & setters
    public String getTenXe() { return tenXe; }
    public void setTenXe(String tenXe) { this.tenXe = tenXe; }

    public BigDecimal getGia() { return gia; }
    public void setGia(BigDecimal gia) { this.gia = gia; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public BigDecimal getThanhTien() { return thanhTien; }
    public void setThanhTien(BigDecimal thanhTien) { this.thanhTien = thanhTien; }
}
