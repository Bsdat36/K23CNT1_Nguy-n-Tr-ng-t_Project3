package com.NTD.k23cnt1.controller;

import com.NTD.k23cnt1.service.LoaiXeService;
import com.NTD.k23cnt1.service.XeMayService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final LoaiXeService loaiXeService;
    private final XeMayService xeMayService;

    public HomeController(LoaiXeService loaiXeService,
                          XeMayService xeMayService) {
        this.loaiXeService = loaiXeService;
        this.xeMayService = xeMayService;
    }

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("dsLoaiXe", loaiXeService.findAll());
        model.addAttribute("dsXe", xeMayService.findAll()); // tạm lấy tất cả

        return "index";
    }
}
