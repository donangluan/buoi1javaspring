package com.example.buoi1javaspring.service;

import com.example.buoi1javaspring.dao.KhachHangDTO;
import com.example.buoi1javaspring.entity.KhachHang;
import com.example.buoi1javaspring.entity.NhanVien;
import com.example.buoi1javaspring.repository.KhachHangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

@Service
public class KhachHangService {

    @Autowired
    private KhachHangRepository khachHangRepository;



        public List<KhachHang> findAll() {

            return khachHangRepository.findAll();
        }

        public List<KhachHangDTO> findAllDTO(){
            return  khachHangRepository.findAll().
                    stream().map(khachHang -> {
                        KhachHangDTO khachHangDTO = new KhachHangDTO();
                        khachHangDTO.setId(khachHang.getId());
                        khachHangDTO.setHoTen(khachHang.getHoTen());
                        khachHangDTO.setEmail(khachHang.getEmail());
                        khachHangDTO.setSoDienThoai(khachHang.getSoDienThoai());
                        khachHangDTO.setDiaChi(khachHang.getDiaChi());
                        return khachHangDTO;
                    }).collect(Collectors.toList());
        }

        public KhachHang getbyId(int id) {
            return khachHangRepository.findById(id).orElse(null);
        }

        public KhachHang create(KhachHangDTO khachHangDTO) {
            KhachHang kh = new KhachHang();

            kh.setHoTen(khachHangDTO.getHoTen());
            kh.setEmail(khachHangDTO.getEmail());
            kh.setSoDienThoai(khachHangDTO.getSoDienThoai());
            kh.setDiaChi(khachHangDTO.getDiaChi());
            return khachHangRepository.save(kh);

        }

        public KhachHang update(KhachHangDTO khachHangDTO) {
            Optional<KhachHang> optional =  khachHangRepository.findById(khachHangDTO.getId());
            if (optional.isPresent()) {
                KhachHang kh = optional.get();
                kh.setHoTen(khachHangDTO.getHoTen());
                kh.setEmail(khachHangDTO.getEmail());
                kh.setSoDienThoai(khachHangDTO.getSoDienThoai());
                kh.setDiaChi(khachHangDTO.getDiaChi());
                return khachHangRepository.save(kh);
            }
            else {
                throw new RuntimeException("khong tim thay id cua khach hang"+ khachHangDTO.getId());
            }


        }

        public void delete(Integer id) {
            khachHangRepository.deleteById(id);

        }

        public Page<KhachHangDTO>serch(String keyword, int page, int size){
            Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());
            Page<KhachHang> pageResult =  khachHangRepository.
                    findByHoTenContainingOrEmailContainingOrSoDienThoaiContaining
                            (keyword,keyword,keyword,pageable);


        return pageResult.map(khachHang -> {
                KhachHangDTO dto = new KhachHangDTO();
                dto.setId(khachHang.getId());
                dto.setHoTen(khachHang.getHoTen());
                dto.setEmail(khachHang.getEmail());
                dto.setSoDienThoai(khachHang.getSoDienThoai());
                dto.setDiaChi(khachHang.getDiaChi());
                return dto;
                }
                );
        }

}
