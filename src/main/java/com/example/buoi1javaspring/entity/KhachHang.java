package com.example.buoi1javaspring.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="khachhang")
public class KhachHang {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    public  int id;


    @Column(name = "ho_ten")
    private String hoTen;

    @Column(name = "email")
    private String email;

    @Column(name = "so_dien_thoai")
    private String soDienThoai;



    @Column(name = "diachi")
    private String diaChi;



}
