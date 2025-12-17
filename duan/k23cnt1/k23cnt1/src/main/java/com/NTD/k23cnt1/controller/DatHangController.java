package com.NTD.k23cnt1.controller;

import com.NTD.k23cnt1.model.User;
import com.NTD.k23cnt1.service.DonHangService;
import com.NTD.k23cnt1.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class DatHangController {

    private final DonHangService donHangService;
    private final UserService userService;

    public DatHangController(DonHangService donHangService,
                             UserService userService) {
        this.donHangService = donHangService;
        this.userService = userService;
    }

    // ===== ĐẶT HÀNG TỪ GIỎ =====
    @PostMapping("/dat-hang")
    public String datHang() {

        User user = userService.getCurrentUser();
        if (user == null) {
            return "redirect:/login";
        }

        donHangService.createFromCart(user);
        return "redirect:/don-hang";
    }
}
