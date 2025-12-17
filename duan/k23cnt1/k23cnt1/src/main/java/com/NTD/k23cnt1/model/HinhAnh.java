package com.NTD.k23cnt1.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hinh_anh")
public class HinhAnh {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String url;

    // ===== NHIỀU ẢNH THUỘC 1 XE =====
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "xe_id",          // ✅ KHỚP DB
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_hinh_anh_xe")
    )
    private XeMay xeMay;

    // ===== Getter / Setter =====
    public Long getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public XeMay getXeMay() {
        return xeMay;
    }

    public void setXeMay(XeMay xeMay) {
        this.xeMay = xeMay;
    }
}
