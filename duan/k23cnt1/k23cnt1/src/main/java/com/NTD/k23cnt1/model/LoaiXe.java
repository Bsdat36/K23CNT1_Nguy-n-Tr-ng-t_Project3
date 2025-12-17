package com.NTD.k23cnt1.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(
        name = "loai_xe",
        uniqueConstraints = @UniqueConstraint(columnNames = "ten_loai")
)
public class LoaiXe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "ten_loai", nullable = false, length = 100)
    private String tenLoai;

    // ===== ẢNH LOẠI XE (PHỤC VỤ ADMIN + INDEX) =====
    @Column(name = "hinh_anh")
    private String hinhAnh;

    // ===== 1 LOẠI - NHIỀU XE =====
    @OneToMany(
            mappedBy = "loaiXe",
            cascade = CascadeType.ALL,
            orphanRemoval = true,
            fetch = FetchType.LAZY
    )
    private List<XeMay> dsXe;

    // ===== GETTER / SETTER =====
    public Long getId() {
        return id;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public List<XeMay> getDsXe() {
        return dsXe;
    }

    public void setDsXe(List<XeMay> dsXe) {
        this.dsXe = dsXe;
    }
}
