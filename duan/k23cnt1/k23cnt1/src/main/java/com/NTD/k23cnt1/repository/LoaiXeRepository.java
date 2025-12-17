package com.NTD.k23cnt1.repository;

import com.NTD.k23cnt1.model.LoaiXe;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LoaiXeRepository extends JpaRepository<LoaiXe, Long> {

    // Kiểm tra trùng tên loại xe (không phân biệt hoa thường)
    boolean existsByTenLoaiIgnoreCase(String tenLoai);

    // Lấy loại xe theo tên (không phân biệt hoa thường)
    Optional<LoaiXe> findByTenLoaiIgnoreCase(String tenLoai);

    // Tìm kiếm theo tên chứa (không phân biệt hoa thường) → cho Admin search
    List<LoaiXe> findByTenLoaiContainingIgnoreCase(String keyword);
}
