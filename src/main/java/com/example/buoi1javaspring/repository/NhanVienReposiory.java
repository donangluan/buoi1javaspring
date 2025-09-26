package com.example.buoi1javaspring.repository;

import com.example.buoi1javaspring.entity.NhanVien;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface NhanVienReposiory extends JpaRepository<NhanVien,Integer> {


    Page<NhanVien> findByTenContainingIgnoreCaseOrSoDienThoaiContainingIgnoreCase(String ten, String sdt, Pageable pageable);


    Page<NhanVien> findAll(Pageable pageable);

    @Query("SELECT nv from NhanVien nv where (:gioiTinh is null or nv.gioiTinh=:gioiTinh) ")
    Page<NhanVien> findByGioiTinh(@Param("gioiTinh") String gioiTinh, Pageable pageable);





        @Query("SELECT nv FROM NhanVien nv WHERE " +
                "(:keyword = '' OR LOWER(nv.ten) LIKE LOWER(:keyword) OR LOWER(nv.soDienThoai) LIKE LOWER(:keyword)) AND " +
                "(:gioiTinh = '' OR nv.gioiTinh = :gioiTinh)")
        Page<NhanVien> timKiemKhongNgaySinh(@Param("keyword") String keyword,
                                            @Param("gioiTinh") String gioiTinh,
                                            Pageable pageable);

        @Query("SELECT nv FROM NhanVien nv WHERE " +
                "(:keyword = '' OR LOWER(nv.ten) LIKE LOWER(:keyword) OR LOWER(nv.soDienThoai) LIKE LOWER(:keyword)) AND " +
                "(:gioiTinh = '' OR nv.gioiTinh = :gioiTinh) AND " +
                "nv.ngaySinh = :ngaySinh")
        Page<NhanVien> timKiemTheoNgaySinh(@Param("keyword") String keyword,
                                           @Param("gioiTinh") String gioiTinh,
                                           @Param("ngaySinh") LocalDate ngaySinh,
                                           Pageable pageable);




}
