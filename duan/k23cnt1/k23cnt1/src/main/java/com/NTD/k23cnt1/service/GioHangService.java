package com.NTD.k23cnt1.service;

import com.NTD.k23cnt1.model.GioHang;
import com.NTD.k23cnt1.model.GioHangItem;
import com.NTD.k23cnt1.model.User;
import com.NTD.k23cnt1.model.XeMay;
import com.NTD.k23cnt1.repository.GioHangItemRepository;
import com.NTD.k23cnt1.repository.GioHangRepository;
import com.NTD.k23cnt1.repository.XeMayRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class GioHangService {

    private final GioHangRepository gioHangRepo;
    private final GioHangItemRepository itemRepo;
    private final XeMayRepository xeMayRepo;

    public GioHangService(GioHangRepository gioHangRepo,
                          GioHangItemRepository itemRepo,
                          XeMayRepository xeMayRepo) {
        this.gioHangRepo = gioHangRepo;
        this.itemRepo = itemRepo;
        this.xeMayRepo = xeMayRepo;
    }

    // ===== LẤY / TẠO GIỎ =====
    public GioHang getOrCreate(User user) {
        GioHang gioHang = gioHangRepo.findByUser(user);

        if (gioHang == null) {
            gioHang = new GioHang();
            gioHang.setUser(user);
            gioHang.setItems(new ArrayList<>());
            gioHangRepo.save(gioHang);
        }
        return gioHang;
    }

    // ===== THÊM VÀO GIỎ =====
    public void addToCart(User user, Long xeId) {

        XeMay xe = xeMayRepo.findById(xeId).orElse(null);
        if (xe == null) return;

        GioHang gioHang = getOrCreate(user);

        for (GioHangItem item : gioHang.getItems()) {
            if (item.getXeMay().getId().equals(xeId)) {
                item.setSoLuong(item.getSoLuong() + 1);
                return;
            }
        }

        GioHangItem item = new GioHangItem();
        item.setGioHang(gioHang);
        item.setXeMay(xe);
        item.setSoLuong(1);
        item.setGiaTaiThoiDiemDat(xe.getGia());
        item.setNgayDat(LocalDateTime.now());

        itemRepo.save(item);
        gioHang.getItems().add(item);
    }
    // ===== LẤY ITEM =====
    @Transactional(readOnly = true)
    public List<GioHangItem> getItems(User user) {
        GioHang gioHang = gioHangRepo.findByUser(user);
        if (gioHang == null) return List.of();

        // 🔥 ÉP HIBERNATE LOAD ITEMS KHI SESSION CÒN MỞ
        gioHang.getItems().size();

        return gioHang.getItems();
    }

    // ===== TỔNG TIỀN =====
    public BigDecimal getTongTien(User user) {
        return getItems(user).stream()
                .map(GioHangItem::getThanhTien)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // ===== XOÁ 1 ITEM =====
    public void removeItem(User user, Long itemId) {
        GioHangItem item = itemRepo.findById(itemId).orElse(null);
        if (item == null) return;

        if (!item.getGioHang().getUser().getId().equals(user.getId())) return;

        itemRepo.delete(item);
    }

    // ===== XOÁ HẾT =====
    public void clear(User user) {
        GioHang gioHang = gioHangRepo.findByUser(user);
        if (gioHang == null) return;

        itemRepo.deleteAll(gioHang.getItems());
        gioHang.getItems().clear();
    }
}
