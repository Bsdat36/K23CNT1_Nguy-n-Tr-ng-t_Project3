package com.NTD.k23cnt1.model;

import jakarta.persistence.*;
import java.util.List;
import java.math.BigDecimal;

@Entity
@Table(name = "xe_may")
public class XeMay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_xe", nullable = false)
    private String tenXe;

    // YEAR trong MySQL → Integer trong Java
    @Column(name = "nam_san_xuat", nullable = false)
    private Integer namSanXuat;

    @Column(name = "phan_khoi")
    private Integer phanKhoi;

    // DECIMAL(15,0) → BigDecimal
    @Column(nullable = false, precision = 15, scale = 0)
    private BigDecimal gia;

    @Column(name = "mo_ta")
    private String moTa;

    @Column(name = "hinh_anh")
    private String hinhAnh;

    // FK loai_id → loai_xe(id)
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "loai_id", nullable = false)
    private LoaiXe loaiXe;

    // Ảnh chi tiết
    @OneToMany(mappedBy = "xeMay", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HinhAnh> dsHinhAnh;

    // ===== Getter / Setter =====
    public Long getId() {
        return id;
    }

    public String getTenXe() {
        return tenXe;
    }

    public void setTenXe(String tenXe) {
        this.tenXe = tenXe;
    }

    public Integer getNamSanXuat() {
        return namSanXuat;
    }

    public void setNamSanXuat(Integer namSanXuat) {
        this.namSanXuat = namSanXuat;
    }

    public Integer getPhanKhoi() {
        return phanKhoi;
    }

    public void setPhanKhoi(Integer phanKhoi) {
        this.phanKhoi = phanKhoi;
    }

    public BigDecimal getGia() {
        return gia;
    }

    public void setGia(BigDecimal gia) {
        this.gia = gia;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public LoaiXe getLoaiXe() {
        return loaiXe;
    }

    public void setLoaiXe(LoaiXe loaiXe) {
        this.loaiXe = loaiXe;
    }

    public List<HinhAnh> getDsHinhAnh() {
        return dsHinhAnh;
    }

    public void setDsHinhAnh(List<HinhAnh> dsHinhAnh) {
        this.dsHinhAnh = dsHinhAnh;
    }
}
