package com.NTD.k23cnt1.service;

import com.NTD.k23cnt1.model.HinhAnh;
import com.NTD.k23cnt1.repository.HinhAnhRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class HinhAnhService {

    private final HinhAnhRepository repo;

    public HinhAnhService(HinhAnhRepository repo) {
        this.repo = repo;
    }

    // Lấy danh sách hình ảnh theo xe
    public List<HinhAnh> findByXeMayId(Long xeId) {
        return repo.findByXeMay_Id(xeId);
    }
}
