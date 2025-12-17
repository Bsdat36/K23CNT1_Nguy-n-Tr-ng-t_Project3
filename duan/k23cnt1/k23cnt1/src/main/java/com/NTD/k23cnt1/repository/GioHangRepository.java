package com.NTD.k23cnt1.repository;

import com.NTD.k23cnt1.model.GioHang;
import com.NTD.k23cnt1.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GioHangRepository extends JpaRepository<GioHang, Long> {
    GioHang findByUser(User user);
}
