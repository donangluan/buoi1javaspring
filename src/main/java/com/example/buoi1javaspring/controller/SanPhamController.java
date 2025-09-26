package com.example.buoi1javaspring.controller;

import com.example.buoi1javaspring.dao.SanPhamDTO;

import com.example.buoi1javaspring.entity.SanPham;
import com.example.buoi1javaspring.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/sanpham-ui")
public class SanPhamController {

    @Autowired
    SanPhamService sanPhamService;

    @GetMapping("/list")
    public String list(Model model) {
        List<SanPhamDTO> sanPhamDTO = sanPhamService.getAllDTO();
        model.addAttribute("sanpham",sanPhamDTO);
        return "/sanpham-list";
    }

    @GetMapping("/add")
    public String addform(Model model) {
        model.addAttribute("sanpham",new SanPhamDTO());
        return "/sanpham-add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute("sanpham") SanPhamDTO sanPhamDTO) {
        sanPhamService.create(sanPhamDTO);
        return "redirect:/sanpham-ui/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id) {
        sanPhamService.delete(id);
        return "redirect:/sanpham-ui/list";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Integer id, Model model) {
        SanPham sp = sanPhamService.getSanPhamById(id.intValue());
        model.addAttribute("sanpham",sp);
        return "/sanpham-update";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Integer id, @ModelAttribute("sanpham") SanPhamDTO spDto) {
        spDto.setId(id);
        sanPhamService.update(spDto);
        return "redirect:/sanpham-ui/list";
    }
}
