package com.NTD.k23cnt1.controller;

import com.NTD.k23cnt1.util.CurrencyUtil;
import com.NTD.k23cnt1.model.LoaiXe;
import com.NTD.k23cnt1.model.User;
import com.NTD.k23cnt1.service.LoaiXeService;
import com.NTD.k23cnt1.service.UserService;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

@ControllerAdvice
public class GlobalControllerAdvice {

    private final UserService userService;
    private final LoaiXeService loaiXeService;

    public GlobalControllerAdvice(UserService userService,
                                  LoaiXeService loaiXeService) {
        this.userService = userService;
        this.loaiXeService = loaiXeService;
    }

    // ===== USER ĐANG ĐĂNG NHẬP =====
    @ModelAttribute("currentUser")
    public User currentUser() {
        return userService.getCurrentUser();
    }

    // ===== FORMAT TIỀN (TOÀN SITE) =====
    @ModelAttribute("currencyUtil")
    public CurrencyUtil currencyUtil() {
        return new CurrencyUtil();
    }

    // ===== DANH SÁCH LOẠI XE (CHO HEADER) =====
    @ModelAttribute("dsLoaiXe")
    public List<LoaiXe> dsLoaiXe() {
        return loaiXeService.findAll();
    }
}
