package com.example.java5cunghahomhinh.de2.service;

import com.example.java5cunghahomhinh.de2.model.SanPham;
import com.example.java5cunghahomhinh.de2.repository.SanPhamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SanPhamService {
    @Autowired
    SanPhamRepository sanPhamRepository;

    public List<SanPham> getAll(){
        return sanPhamRepository.findAll();
    }

}
