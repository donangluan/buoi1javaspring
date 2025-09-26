package com.example.buoi1javaspring.repository;

import com.example.buoi1javaspring.entity.KhachHang;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface KhachHangRepository extends JpaRepository<KhachHang, Integer> {

Page<KhachHang> findByHoTenContainingOrEmailContainingOrSoDienThoaiContaining(
        String hoTen, String email, String soDienThoai, Pageable pageable);
}
