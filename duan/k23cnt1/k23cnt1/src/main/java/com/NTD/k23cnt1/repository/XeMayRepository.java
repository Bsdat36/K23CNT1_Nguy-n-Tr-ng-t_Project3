package com.NTD.k23cnt1.repository;

import com.NTD.k23cnt1.model.XeMay;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface XeMayRepository extends JpaRepository<XeMay, Long> {

    // 1. Lấy tất cả xe theo loại
    List<XeMay> findByLoaiXe_Id(Long loaiId);

    // 2. Lấy tất cả xe cùng loại nhưng ngoại trừ xe hiện tại
    List<XeMay> findByLoaiXe_IdAndIdNot(Long loaiId, Long id);

    // 3. Tìm kiếm nhiều từ khóa trên tên xe hoặc mô tả
    @Query("SELECT x FROM XeMay x WHERE " +
            "LOWER(x.tenXe) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(x.moTa) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<XeMay> searchMultipleKeywords(@Param("keyword") String keyword);

    // 4. Lấy xe tiêu biểu theo loại (giá thấp nhất)
    XeMay findFirstByLoaiXe_IdOrderByGiaAsc(Long loaiId);

    // 5. Lấy top xe mới nhất theo năm sản xuất, dùng Pageable
    @Query("SELECT x FROM XeMay x ORDER BY x.namSanXuat DESC")
    List<XeMay> findTopByOrderByNamSanXuatDesc(Pageable pageable);
}
