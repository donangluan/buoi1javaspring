package com.example.buoi1javaspring.repository;

import com.example.buoi1javaspring.entity.SanPham;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

@Repository
public interface SanPhamRepository extends JpaRepository<SanPham, Integer> {
}
