package com.example.buoi1javaspring.service;

import com.example.buoi1javaspring.dao.SanPhamDTO;
import com.example.buoi1javaspring.entity.SanPham;
import com.example.buoi1javaspring.repository.SanPhamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SanPhamService {

    @Autowired
    private SanPhamRepository sanPhamRepository;

    public List<SanPham> getall() {

       return sanPhamRepository.findAll();

    }

    public List<SanPhamDTO> getAllDTO(){

        return sanPhamRepository.findAll().stream().
                map(sp -> {
                    SanPhamDTO sanPhamDTO = new SanPhamDTO();
                    sanPhamDTO.setId(sp.getId());
                    sanPhamDTO.setMa(sp.getMa());
                    sanPhamDTO.setTenSP(sp.getTenSP());
                    sanPhamDTO.setMoTa(sp.getMoTa());
                    sanPhamDTO.setGia(sp.getGia());
                    sanPhamDTO.setSoLuong(sp.getSoLuong());
                    sanPhamDTO.setLoai(sp.getLoai());

                    return sanPhamDTO;
                }).collect(Collectors.toList());

    }

    public SanPham getSanPhamById(int id) {
        return sanPhamRepository.findById(id).orElse(null);
    }

    public SanPham create(SanPhamDTO sanPhamDTO) {
        SanPham sanPham = new SanPham();
        sanPham.setMa(sanPhamDTO.getMa());
        sanPham.setTenSP(sanPhamDTO.getTenSP());
        sanPham.setMoTa(sanPhamDTO.getMoTa());
        sanPham.setGia(sanPhamDTO.getGia());
        sanPham.setSoLuong(sanPhamDTO.getSoLuong());
        sanPham.setLoai(sanPhamDTO.getLoai());
        return sanPhamRepository.save(sanPham);

    }

    public void delete(int id) {
        sanPhamRepository.deleteById(id);
    }

    public SanPham update(SanPhamDTO sanPhamDTO) {
        Optional<SanPham> optionalSanPham = sanPhamRepository.findById(sanPhamDTO.getId());
        if (optionalSanPham.isPresent()) {
            SanPham sanPham = optionalSanPham.get();
            sanPham.setMa(sanPhamDTO.getMa());
            sanPham.setTenSP(sanPhamDTO.getTenSP());
            sanPham.setMoTa(sanPhamDTO.getMoTa());
            sanPham.setGia(sanPhamDTO.getGia());
            sanPham.setSoLuong(sanPhamDTO.getSoLuong());
            sanPham.setLoai(sanPhamDTO.getLoai());
            return sanPhamRepository.save(sanPham);
        }
        else throw new RuntimeException("không tìm thấy id của sản phẩm" + sanPhamDTO.getId());

    }

    }


