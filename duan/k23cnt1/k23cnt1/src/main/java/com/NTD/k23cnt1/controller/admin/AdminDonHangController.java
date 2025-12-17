package com.NTD.k23cnt1.controller.admin;

import com.NTD.k23cnt1.model.enums.TrangThaiDonHang;
import com.NTD.k23cnt1.service.DonHangService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/don-hang")
public class AdminDonHangController {

    private final DonHangService donHangService;

    public AdminDonHangController(DonHangService donHangService) {
        this.donHangService = donHangService;
    }

    // ===== DANH SÁCH ĐƠN HÀNG =====
    @GetMapping
    public String list(Model model) {
        model.addAttribute("donHangs", donHangService.getAllOrders());
        return "admin/don-hang/list";
    }

    // ===== CẬP NHẬT TRẠNG THÁI =====
    @PostMapping("/update-status")
    public String updateStatus(@RequestParam("id") Long id,
                               @RequestParam("status") TrangThaiDonHang status) {
        donHangService.updateStatus(id, status);
        return "redirect:/admin/don-hang";
    }
}
