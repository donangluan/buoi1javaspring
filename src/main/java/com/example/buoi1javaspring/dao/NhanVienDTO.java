package com.example.buoi1javaspring.dao;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Date;

@Data

public class NhanVienDTO {


    private Integer id;

    @NotBlank(message = "họ tên không được để trống")
    private String ten;

    @NotNull(message = "ngày sinh không được để trống ")
    @DateTimeFormat(pattern = "dd/MM/yyyy")
    private LocalDate ngaySinh;


    private String gioiTinh;


    @Size(min = 10, max=11, message = "số điện thoại phải từ 10-11 số")
    private String soDienThoai;
    @NotBlank(message = "địa chỉ không được để trống")
    private String diaChi;
    @NotNull(message = "lương không được để trống ")
    private BigDecimal luong;
}
