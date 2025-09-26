package com.example.buoi1javaspring.dao;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
public class KhachHangDTO {




    public  int id;



    private String hoTen;


    private String email;


    private String soDienThoai;


    private String diaChi;
}
