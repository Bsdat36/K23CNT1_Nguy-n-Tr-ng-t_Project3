package com.NTD.k23cnt1.controller;

import com.NTD.k23cnt1.model.XeMay;
import com.NTD.k23cnt1.service.XeMayService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/xe")
public class XeMayController {

    private final XeMayService xeMayService;

    public XeMayController(XeMayService xeMayService) {
        this.xeMayService = xeMayService;
    }

    // ===== CHI TIẾT XE =====
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {

        XeMay xe = xeMayService.findById(id);
        if (xe == null) {
            return "redirect:/";
        }

        model.addAttribute("xe", xe);

        // 🔒 NULL SAFE – KHÔNG CÒN LỖI 500
        if (xe.getLoaiXe() != null) {
            model.addAttribute(
                    "xeCungLoai",
                    xeMayService.findByLoaiExceptCurrent(
                            xe.getLoaiXe().getId(),
                            xe.getId()
                    )
            );
        } else {
            model.addAttribute("xeCungLoai", List.of());
        }

        return "chi-tiet-xe";
    }
}
