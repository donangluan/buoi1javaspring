package com.example.buoi1javaspring.controller;

import com.example.buoi1javaspring.dao.NhanVienDTO;
import com.example.buoi1javaspring.entity.NhanVien;
import com.example.buoi1javaspring.service.NhanVienService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/nhanvien")
public class NhanVienRestController {

    @Autowired
    private NhanVienService nhanVienService;

    @GetMapping()
        public ResponseEntity<List<NhanVienDTO>> getNhanVienDTO(){
            List<NhanVienDTO> list = nhanVienService.getAllResponse1();
            return ResponseEntity.ok(list);

        }

    }

