package com.NTD.k23cnt1.controller;

import com.NTD.k23cnt1.util.CurrencyUtil;

import com.NTD.k23cnt1.model.User;
import com.NTD.k23cnt1.service.GioHangService;
import com.NTD.k23cnt1.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/gio-hang")
public class GioHangController {

    private final GioHangService gioHangService;
    private final UserService userService;

    public GioHangController(GioHangService gioHangService, UserService userService) {
        this.gioHangService = gioHangService;
        this.userService = userService;
    }

    // XEM GIỎ
    @GetMapping
    public String view(Model model) {
        User user = userService.getCurrentUser();
        if (user == null) return "redirect:/login";

        model.addAttribute("cartItems", gioHangService.getItems(user));
        model.addAttribute("tongTien", gioHangService.getTongTien(user));
        model.addAttribute("currencyUtil", new CurrencyUtil()); // ← DÁN DÒNG NÀY
        return "cart/view";
    }

    // THÊM
    @PostMapping("/add/{id}")
    public String add(@PathVariable Long id) {
        User user = userService.getCurrentUser();
        if (user == null) return "redirect:/login";

        gioHangService.addToCart(user, id);
        return "redirect:/gio-hang";
    }

    // XOÁ 1
    @PostMapping("/remove/{id}")
    public String remove(@PathVariable Long id) {
        User user = userService.getCurrentUser();
        if (user == null) return "redirect:/login";

        gioHangService.removeItem(user, id);
        return "redirect:/gio-hang";
    }

    // XOÁ HẾT
    @PostMapping("/clear")
    public String clear() {
        User user = userService.getCurrentUser();
        if (user == null) return "redirect:/login";

        gioHangService.clear(user);
        return "redirect:/gio-hang";
    }
}
