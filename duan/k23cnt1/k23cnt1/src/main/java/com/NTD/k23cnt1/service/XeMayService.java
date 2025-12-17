package com.NTD.k23cnt1.service;

import com.NTD.k23cnt1.model.XeMay;
import com.NTD.k23cnt1.repository.XeMayRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class XeMayService {

    private final XeMayRepository repo;

    public XeMayService(XeMayRepository repo) {
        this.repo = repo;
    }

    // ADMIN – danh sách
    public List<XeMay> findAll() {
        return repo.findAll();
    }

    // USER – chi tiết
    public XeMay findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    // ADMIN – thêm / sửa
    public XeMay save(XeMay xe) {
        return repo.save(xe);
    }

    // ADMIN – xoá
    public void delete(Long id) {
        repo.deleteById(id);
    }

    // ADMIN – tìm kiếm
    public List<XeMay> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return repo.findAll();
        }
        return repo.searchMultipleKeywords(keyword);
    }

    // USER – xe cùng loại
    public List<XeMay> findByLoaiExceptCurrent(Long loaiId, Long xeId) {
        return repo.findByLoaiXe_IdAndIdNot(loaiId, xeId);
    }
}
