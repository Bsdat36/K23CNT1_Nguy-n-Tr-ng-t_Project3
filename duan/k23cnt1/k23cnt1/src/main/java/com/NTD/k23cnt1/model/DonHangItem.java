package com.NTD.k23cnt1.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "don_hang_item")
public class DonHangItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "don_hang_id")
    private DonHang donHang;

    @ManyToOne
    @JoinColumn(name = "xe_id")
    private XeMay xeMay; // <- bắt buộc để getXeMay()

    private int soLuong;

    private BigDecimal giaMua;

    @Transient
    public BigDecimal getThanhTien() {
        return giaMua.multiply(BigDecimal.valueOf(soLuong));
    }

    // getters / setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public DonHang getDonHang() { return donHang; }
    public void setDonHang(DonHang donHang) { this.donHang = donHang; }

    public XeMay getXeMay() { return xeMay; }
    public void setXeMay(XeMay xeMay) { this.xeMay = xeMay; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public BigDecimal getGiaMua() { return giaMua; }
    public void setGiaMua(BigDecimal giaMua) { this.giaMua = giaMua; }
}
