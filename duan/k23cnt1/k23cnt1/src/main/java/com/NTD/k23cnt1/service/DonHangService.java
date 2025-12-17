package com.NTD.k23cnt1.service;

import com.NTD.k23cnt1.model.*;
import com.NTD.k23cnt1.model.enums.TrangThaiDonHang;
import com.NTD.k23cnt1.repository.*;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class DonHangService {

    private final DonHangRepository donHangRepo;
    private final DonHangItemRepository donHangItemRepo;
    private final GioHangRepository gioHangRepo;

    public DonHangService(DonHangRepository donHangRepo,
                          DonHangItemRepository donHangItemRepo,
                          GioHangRepository gioHangRepo) {
        this.donHangRepo = donHangRepo;
        this.donHangItemRepo = donHangItemRepo;
        this.gioHangRepo = gioHangRepo;
    }

    // ===== 1. TẠO ĐƠN HÀNG TỪ GIỎ =====
    @Transactional
    public DonHang createFromCart(User user) {

        // ❌ KHÔNG dùng orElse
        GioHang gioHang = gioHangRepo.findByUser(user);

        if (gioHang == null ||
                gioHang.getItems() == null ||
                gioHang.getItems().isEmpty()) {
            return null;
        }

        // 1️⃣ Tạo đơn hàng
        DonHang donHang = new DonHang();
        donHang.setUser(user);
        donHang.setNgayTao(LocalDateTime.now());
        donHang.setTrangThai(TrangThaiDonHang.MOI);
        donHangRepo.save(donHang);

        // 2️⃣ Copy item từ giỏ → đơn
        for (GioHangItem cartItem : gioHang.getItems()) {

            DonHangItem item = new DonHangItem();
            item.setDonHang(donHang);
            item.setXeMay(cartItem.getXeMay());
            item.setGiaMua(cartItem.getXeMay().getGia());
            item.setSoLuong(cartItem.getSoLuong());

            donHangItemRepo.save(item);
        }

        // 3️⃣ Xoá toàn bộ giỏ hàng
        gioHang.getItems().clear();

        return donHang;
    }

    // ===== 2. LỊCH SỬ ĐƠN HÀNG (USER) =====
    public List<DonHang> getOrderHistory(User user) {
        return donHangRepo.findByUserOrderByNgayTaoDesc(user);
    }

    // ===== 3. ADMIN: LẤY TẤT CẢ ĐƠN =====
    public List<DonHang> getAllOrders() {
        return donHangRepo.findAll();
    }

    // ===== 4. ADMIN: CẬP NHẬT TRẠNG THÁI =====
    @Transactional
    public void updateStatus(Long donHangId, TrangThaiDonHang status) {

        DonHang donHang = donHangRepo.findById(donHangId).orElse(null);
        if (donHang == null) return;

        donHang.setTrangThai(status);
    }
}
