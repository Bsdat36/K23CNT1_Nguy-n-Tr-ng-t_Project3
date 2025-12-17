package com.NTD.k23cnt1.controller.admin;

import com.NTD.k23cnt1.model.XeMay;
import com.NTD.k23cnt1.service.LoaiXeService;
import com.NTD.k23cnt1.service.XeMayService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/xe")
public class AdminXeMayController {

    private final XeMayService xeMayService;
    private final LoaiXeService loaiXeService;

    public AdminXeMayController(XeMayService xeMayService, LoaiXeService loaiXeService) {
        this.xeMayService = xeMayService;
        this.loaiXeService = loaiXeService;
    }

    // DANH SÁCH + TÌM
    @GetMapping
    public String list(@RequestParam(required = false) String keyword, Model model) {
        model.addAttribute("dsXe", xeMayService.search(keyword));
        model.addAttribute("keyword", keyword);
        return "admin/xe/list";
    }

    // FORM THÊM
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("xe", new XeMay());
        model.addAttribute("dsLoaiXe", loaiXeService.findAll());
        return "admin/xe/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute XeMay xe,
                       @RequestParam Long loaiXeId) {

        xe.setLoaiXe(loaiXeService.findById(loaiXeId));
        xeMayService.save(xe);

        return "redirect:/admin/xe";
    }


    // FORM SỬA
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("xe", xeMayService.findById(id));
        model.addAttribute("dsLoaiXe", loaiXeService.findAll());
        return "admin/xe/form";
    }

    // XOÁ
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        xeMayService.delete(id);
        return "redirect:/admin/xe";
    }
}
