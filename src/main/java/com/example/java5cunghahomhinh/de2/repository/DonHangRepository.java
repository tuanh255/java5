package com.example.java5cunghahomhinh.de2.repository;

import com.example.java5cunghahomhinh.de2.model.DonHang;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DonHangRepository extends JpaRepository<DonHang,Integer> {
    List<DonHang> getDonHangByTenKhachHangContaining(String tenKhachHang);
}
