package com.example.buoi1javaspring.service;

import com.example.buoi1javaspring.dao.NhanVienDTO;
import com.example.buoi1javaspring.entity.NhanVien;
import com.example.buoi1javaspring.repository.NhanVienReposiory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class NhanVienService {

    @Autowired
    public NhanVienReposiory repository;

    public List<NhanVien> getAll() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public List<NhanVienDTO> getAllResponse() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "id"))
                .stream().map(nv -> {
            NhanVienDTO dto = new NhanVienDTO();
            dto.setId(nv.getId());
            dto.setTen(nv.getTen());
                    dto.setNgaySinh(nv.getNgaySinh());
            dto.setGioiTinh(nv.getGioiTinh());


            dto.setSoDienThoai(nv.getSoDienThoai());
                    dto.setDiaChi(nv.getDiaChi());
                    dto.setLuong(nv.getLuong());
            return dto;
        }).collect(Collectors.toList());
    }

    public List<NhanVienDTO> getAllResponse1() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "id"))
                .stream().map(nv -> {
                    NhanVienDTO dto = new NhanVienDTO();
                    dto.setId(nv.getId());
                    dto.setTen(nv.getTen());
                    dto.setNgaySinh(nv.getNgaySinh());
                    dto.setGioiTinh(nv.getGioiTinh());


                    dto.setSoDienThoai(nv.getSoDienThoai());
                    dto.setDiaChi(nv.getDiaChi());
                    dto.setLuong(nv.getLuong());
                    return dto;
                }).collect(Collectors.toList());
    }

    public NhanVien getById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public NhanVien create(NhanVienDTO dto) {
        NhanVien nv = new NhanVien();

        nv.setTen(dto.getTen());
        nv.setNgaySinh(dto.getNgaySinh());
        nv.setGioiTinh(dto.getGioiTinh());
        nv.setSoDienThoai(dto.getSoDienThoai());
        nv.setDiaChi(dto.getDiaChi());

        nv.setLuong(dto.getLuong());
        return repository.save(nv);
    }

    public NhanVien update(NhanVienDTO dto) {
        Optional<NhanVien> optional = repository.findById(dto.getId());
        if (optional.isPresent()) {
            NhanVien nv = optional.get();
            nv.setTen(dto.getTen());
            nv.setNgaySinh(dto.getNgaySinh());
            nv.setGioiTinh(dto.getGioiTinh());
            nv.setSoDienThoai(dto.getSoDienThoai());
            nv.setDiaChi(dto.getDiaChi());


            nv.setLuong(dto.getLuong());


            return repository.save(nv);
        } else {
            throw new RuntimeException("Không tìm thấy nhân viên với ID: " + dto.getId());
        }
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }

    public Page<NhanVien> searchByKeyword(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return repository.findByTenContainingIgnoreCaseOrSoDienThoaiContainingIgnoreCase(keyword, keyword, pageable);
    }



    public Page<NhanVien> getPage(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
        return repository.findAll(pageable);
    }

    public Page<NhanVien> getNhanVienTheoGioiTinh(String gioiTinh, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return repository.findByGioiTinh(gioiTinh, pageable);

    }



    public Page<NhanVien> timKiemVaLoc(String keyword, String gioiTinh, LocalDate ngaySinh, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        String processedKeyword = (keyword != null && !keyword.trim().isEmpty())
                ? "%" + keyword.trim().toLowerCase() + "%"
                : "";

        String processedGioiTinh = (gioiTinh != null) ? gioiTinh.trim() : "";

        try {
            if (ngaySinh != null) {
                return repository.timKiemTheoNgaySinh(processedKeyword, processedGioiTinh, ngaySinh, pageable);
            } else {
                return repository.timKiemKhongNgaySinh(processedKeyword, processedGioiTinh, pageable);
            }
        } catch (Exception e) {
            System.out.println("❌ Lỗi truy vấn: " + e.getMessage());
            System.out.println("Tham số truyền vào:");
            System.out.println("keyword = " + processedKeyword);
            System.out.println("gioiTinh = " + processedGioiTinh);
            System.out.println("ngaySinh = " + ngaySinh);
            e.printStackTrace();
            return Page.empty(pageable);
        }
    }



}
