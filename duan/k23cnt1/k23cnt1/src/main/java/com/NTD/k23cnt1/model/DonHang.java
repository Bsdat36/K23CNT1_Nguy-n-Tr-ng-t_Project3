package com.NTD.k23cnt1.model;

import com.NTD.k23cnt1.model.enums.TrangThaiDonHang;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "don_hang")
public class DonHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @OneToMany(mappedBy = "donHang", cascade = CascadeType.ALL)
    private List<DonHangItem> items;

    @Enumerated(EnumType.STRING) // <- bắt buộc, lưu enum dưới dạng String
    private TrangThaiDonHang trangThai;

    private LocalDateTime ngayTao;

    // getters / setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public List<DonHangItem> getItems() { return items; }
    public void setItems(List<DonHangItem> items) { this.items = items; }

    public TrangThaiDonHang getTrangThai() { return trangThai; }
    public void setTrangThai(TrangThaiDonHang trangThai) { this.trangThai = trangThai; }

    public LocalDateTime getNgayTao() { return ngayTao; }
    public void setNgayTao(LocalDateTime ngayTao) { this.ngayTao = ngayTao; }
}
