package com.NTD.k23cnt1.service;

import com.NTD.k23cnt1.model.LoaiXe;
import com.NTD.k23cnt1.repository.LoaiXeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoaiXeService {

    private final LoaiXeRepository repo;

    public LoaiXeService(LoaiXeRepository repo) {
        this.repo = repo;
    }

    public List<LoaiXe> findAll() {
        return repo.findAll();
    }

    public LoaiXe findById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void save(LoaiXe loaiXe) {
        repo.save(loaiXe);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
