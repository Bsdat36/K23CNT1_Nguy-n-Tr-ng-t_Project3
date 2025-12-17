package com.NTD.k23cnt1.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "gio_hang_item",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"gio_hang_id", "xe_id"})
        }
)
public class GioHangItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ===== THUỘC GIỎ HÀNG =====
    @ManyToOne
    @JoinColumn(name = "gio_hang_id", nullable = false)
    private GioHang gioHang;

    // ===== XE =====
    @ManyToOne
    @JoinColumn(name = "xe_id", nullable = false)
    private XeMay xeMay;

    // ===== DỮ LIỆU =====
    private int soLuong;

    @Column(name = "gia_tai_thoi_diem_dat", nullable = false)
    private BigDecimal giaTaiThoiDiemDat;

    private LocalDateTime ngayDat;

    // ===== TÍNH THÀNH TIỀN =====
    @Transient
    public BigDecimal getThanhTien() {
        if (giaTaiThoiDiemDat == null) return BigDecimal.ZERO;
        return giaTaiThoiDiemDat.multiply(BigDecimal.valueOf(soLuong));
    }

    // ===== GETTER / SETTER =====
    public Long getId() {
        return id;
    }

    public GioHang getGioHang() {
        return gioHang;
    }

    public void setGioHang(GioHang gioHang) {
        this.gioHang = gioHang;
    }

    public XeMay getXeMay() {
        return xeMay;
    }

    public void setXeMay(XeMay xeMay) {
        this.xeMay = xeMay;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public BigDecimal getGiaTaiThoiDiemDat() {
        return giaTaiThoiDiemDat;
    }

    public void setGiaTaiThoiDiemDat(BigDecimal giaTaiThoiDiemDat) {
        this.giaTaiThoiDiemDat = giaTaiThoiDiemDat;
    }

    public LocalDateTime getNgayDat() {
        return ngayDat;
    }

    public void setNgayDat(LocalDateTime ngayDat) {
        this.ngayDat = ngayDat;
    }
}
