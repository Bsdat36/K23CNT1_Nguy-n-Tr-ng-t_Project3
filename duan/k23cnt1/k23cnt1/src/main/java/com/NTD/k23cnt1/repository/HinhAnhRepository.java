package com.NTD.k23cnt1.repository;

import com.NTD.k23cnt1.model.HinhAnh;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HinhAnhRepository extends JpaRepository<HinhAnh, Long> {

    // Lấy danh sách hình ảnh theo xe
    List<HinhAnh> findByXeMay_Id(Long xeId);
}
