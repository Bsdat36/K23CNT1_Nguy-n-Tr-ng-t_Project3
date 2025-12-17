package com.NTD.k23cnt1.dto;

import com.NTD.k23cnt1.model.enums.TrangThaiDonHang;
import java.math.BigDecimal;

public class GioHangItemDTO {

    private Long id;          // ID của GioHangItem
    private Long xeId;
    private String tenXe;
    private BigDecimal gia;
    private int soLuong;
    private BigDecimal thanhTien;
    private TrangThaiDonHang trangThai;

    public GioHangItemDTO() {}

    public GioHangItemDTO(Long id, Long xeId, String tenXe, BigDecimal gia, int soLuong, TrangThaiDonHang trangThai) {
        this.id = id;
        this.xeId = xeId;
        this.tenXe = tenXe;
        this.gia = gia;
        this.soLuong = soLuong;
        this.trangThai = trangThai;
        this.thanhTien = gia.multiply(BigDecimal.valueOf(soLuong));
    }

    // getters và setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getXeId() { return xeId; }
    public void setXeId(Long xeId) { this.xeId = xeId; }

    public String getTenXe() { return tenXe; }
    public void setTenXe(String tenXe) { this.tenXe = tenXe; }

    public BigDecimal getGia() { return gia; }
    public void setGia(BigDecimal gia) { this.gia = gia; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public BigDecimal getThanhTien() { return thanhTien; }
    public void setThanhTien(BigDecimal thanhTien) { this.thanhTien = thanhTien; }

    public TrangThaiDonHang getTrangThai() { return trangThai; }
    public void setTrangThai(TrangThaiDonHang trangThai) { this.trangThai = trangThai; }
}
