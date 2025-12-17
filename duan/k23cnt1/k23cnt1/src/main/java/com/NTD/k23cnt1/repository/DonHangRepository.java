package com.NTD.k23cnt1.repository;

import com.NTD.k23cnt1.model.DonHang;
import com.NTD.k23cnt1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DonHangRepository extends JpaRepository<DonHang, Long> {

    // Lịch sử đơn hàng của user (mới nhất trước)
    List<DonHang> findByUserOrderByNgayTaoDesc(User user);
}
