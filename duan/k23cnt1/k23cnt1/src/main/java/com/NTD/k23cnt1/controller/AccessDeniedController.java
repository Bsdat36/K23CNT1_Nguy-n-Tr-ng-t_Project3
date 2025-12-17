package com.NTD.k23cnt1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccessDeniedController {

    // ===== TRANG KHÔNG CÓ QUYỀN =====
    @GetMapping("/403")
    public String accessDenied() {
        return "error/403";
    }
}
