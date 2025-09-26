package com.example.buoi1javaspring.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.NotFound;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Data
@Table(name = "nhanvien", schema = "public")
public class NhanVien {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(name = "ten", nullable = false)
    private String ten;

    @Column(name = "dia_chi" )

    private String diaChi;

    @Column(name = "gioi_tinh")
    private String gioiTinh;

    @Column(name = "luong")
    private BigDecimal luong;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "ngay_sinh")
    private LocalDate ngaySinh;

    @Column(name = "so_dien_thoai")
    private String soDienThoai;

}
