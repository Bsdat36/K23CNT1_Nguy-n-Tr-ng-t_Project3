package com.NTD.k23cnt1.dto;

import com.NTD.k23cnt1.model.enums.TrangThaiDonHang;
import java.math.BigDecimal;
import java.util.List;

public class DonHangDTO {

    private Long id;
    private String username;
    private String ngayTao;
    private TrangThaiDonHang trangThai; // enum chuẩn

    private List<DonHangItemDTO> items;
    private BigDecimal tongTien;

    public DonHangDTO() {}

    // getters & setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getNgayTao() { return ngayTao; }
    public void setNgayTao(String ngayTao) { this.ngayTao = ngayTao; }

    public TrangThaiDonHang getTrangThai() { return trangThai; }
    public void setTrangThai(TrangThaiDonHang trangThai) { this.trangThai = trangThai; }

    public List<DonHangItemDTO> getItems() { return items; }
    public void setItems(List<DonHangItemDTO> items) { this.items = items; }

    public BigDecimal getTongTien() { return tongTien; }
    public void setTongTien(BigDecimal tongTien) { this.tongTien = tongTien; }
}
