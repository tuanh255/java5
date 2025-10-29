package com.example.java5cunghahomhinh.de3.service;

import com.example.java5cunghahomhinh.de3.model.Phong;
import com.example.java5cunghahomhinh.de3.repository.PhongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhongService {
    @Autowired
    PhongRepository phongRepository;

    public List<Phong> getPhong() {
        return phongRepository.findAll();
    }
}
