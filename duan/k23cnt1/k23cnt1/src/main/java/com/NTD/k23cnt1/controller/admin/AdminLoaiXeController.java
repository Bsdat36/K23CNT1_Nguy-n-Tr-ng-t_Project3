package com.NTD.k23cnt1.controller.admin;

import com.NTD.k23cnt1.service.LoaiXeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin/loai-xe")
public class AdminLoaiXeController {

    private final LoaiXeService loaiXeService;

    public AdminLoaiXeController(LoaiXeService loaiXeService) {
        this.loaiXeService = loaiXeService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("dsLoaiXe", loaiXeService.findAll());
        return "admin/loai-xe/list";
    }
}
