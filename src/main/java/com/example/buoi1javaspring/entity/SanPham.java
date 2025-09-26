package com.example.buoi1javaspring.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="sanpham")
public class SanPham {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String ma;
    @Column(name="tensp")
    private String tenSP;
    @Column(name="mo_ta")
    private String moTa;

    private Double gia;
    @Column(name="so_luong")
    private Integer soLuong;

    private String loai;
}
