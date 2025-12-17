package com.NTD.k23cnt1.controller;

import com.NTD.k23cnt1.model.User;
import com.NTD.k23cnt1.service.DonHangService;
import com.NTD.k23cnt1.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DonHangController {

    private final DonHangService donHangService;
    private final UserService userService;

    public DonHangController(DonHangService donHangService,
                             UserService userService) {
        this.donHangService = donHangService;
        this.userService = userService;
    }

    // ===== LỊCH SỬ ĐƠN HÀNG CỦA USER =====
    @GetMapping("/don-hang")
    public String orderHistory(Model model) {

        User user = userService.getCurrentUser();
        if (user == null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "dsDonHang",
                donHangService.getOrderHistory(user)
        );

        return "order/history";
    }
}
