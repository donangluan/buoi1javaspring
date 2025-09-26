package com.example.buoi1javaspring.controller;

import com.example.buoi1javaspring.dao.NhanVienDTO;
import com.example.buoi1javaspring.entity.NhanVien;
import com.example.buoi1javaspring.service.NhanVienService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/nhanvien-ui")
public class NhanVienController {


    @Autowired
    public NhanVienService nhanVienService;

    @GetMapping("/list")
    public String showList(@RequestParam(defaultValue = "0") int page,
                           @RequestParam(defaultValue = "3") int size,
                           @RequestParam(required = false) String keyword,
                           @RequestParam(required = false) String gioiTinh,
                           @RequestParam(required = false)
                               @DateTimeFormat(pattern = "dd/MM/yyyy")
                               LocalDate  ngaySinh,
                           Model model,
                           HttpSession session) {


        Page<NhanVien> nhanVienPage = nhanVienService.timKiemVaLoc(keyword, gioiTinh, ngaySinh, page, size);
        model.addAttribute("keyword", keyword);
        model.addAttribute("gioiTinh", gioiTinh);
        model.addAttribute("nhanVienPage", nhanVienPage);
        model.addAttribute("ngaySinh", ngaySinh);
        return "nhanvien-list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        NhanVienDTO nhanVienDTO = new NhanVienDTO();
        nhanVienDTO.setGioiTinh("Nữ");
        model.addAttribute("nhanvienDTO",nhanVienDTO );

        return "nhanvien-add";
    }

    @PostMapping("/add")
    public String addForm(@Valid @ModelAttribute("nhanvienDTO")
                              NhanVienDTO nhanvienDTO, BindingResult bindingResult,
                          Model model, RedirectAttributes redirectAttributes) {

        if(bindingResult.hasErrors()) {
            return "nhanvien-add";
        }
        nhanVienService.create(nhanvienDTO);
        redirectAttributes.addFlashAttribute("successMessage", "Thêm thành công nhân viên mới");
        return "redirect:/nhanvien-ui/list";

    }


    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        NhanVien nv = nhanVienService.getById(id.intValue());
        model.addAttribute("nhanvien", nv);
        return "nhanvien-update"; //
    }

    @PostMapping("/update/{id}")
    public String updatenhanvien(@PathVariable Integer id,
                                 @ModelAttribute("nhanvien") NhanVienDTO nhanvienDTO,
                                 RedirectAttributes redirectAttributes
    ) {
    nhanvienDTO.setId(id);
    nhanVienService.update(nhanvienDTO);
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật nhân viên thành công!");
    return  "redirect:/nhanvien-ui/list";


    }

    @GetMapping("/delete/{id}")
    public String deletenhanvien(@PathVariable Integer id) {
        nhanVienService.delete(id);
        return "redirect:/nhanvien-ui/list";
    }










}
