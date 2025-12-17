package com.NTD.k23cnt1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class NotFoundController {

    // ===== TRANG KHÔNG TỒN TẠI =====
    @GetMapping("/404")
    public String notFound() {
        return "error/404";
    }
}
