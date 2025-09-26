package com.example.buoi1javaspring.controller;

import com.example.buoi1javaspring.dao.KhachHangDTO;
import com.example.buoi1javaspring.entity.KhachHang;
import com.example.buoi1javaspring.service.KhachHangService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/khachhang-ui")
public class KhachHangController {

    @Autowired
    private KhachHangService khachHangService;

    @GetMapping("/list")
    public String getKhachHangController(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model) {
        Page<KhachHangDTO> result  = khachHangService.serch(keyword,page,3);
        model.addAttribute("khachhangs", result.getContent());
        model.addAttribute("totalPages", result.getTotalPages());
        model.addAttribute("currentPage", page);
        model.addAttribute("keyword", keyword);
        return "khachhang-list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("khachhang", new KhachHang());
        return "khachhang-add";
    }

    @PostMapping("/add")
    public String createKhachHang(@ModelAttribute("khachhangDTO") KhachHangDTO khachHangDTO) {
        khachHangService.create(khachHangDTO);
        return "redirect:/khachhang-ui/list";

    }

    @GetMapping("/delete/{id}")
    public String deleteKhachHang(@PathVariable Integer id) {
        khachHangService.delete(id);
        return "redirect:/khachhang-ui/list";
    }

    @GetMapping("/edit/{id}")
    public String editKhachHang(@PathVariable Integer id, Model model) {
        KhachHang kh = khachHangService.getbyId(id.intValue());
        model.addAttribute("khachhang", kh);
        return "khachhang-update";
    }

    @PostMapping("/update/{id}")
    public String updateKhachHang(@PathVariable Integer id, @ModelAttribute("khachhang" ) KhachHangDTO khachHangDTO) {
        khachHangDTO.setId(id);
        khachHangService.update(khachHangDTO);
        return "redirect:/khachhang-ui/list";
    }
}
