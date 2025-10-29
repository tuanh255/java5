package com.example.java5cunghahomhinh.de3.repository;

import com.example.java5cunghahomhinh.de3.model.DatPhong;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DatPhongRepository extends JpaRepository<DatPhong,Integer> {
    List<DatPhong> getDatPhongByTenKhachHangContaining(String name);

    List<DatPhong> findAllByOrderBySoDemDatDesc();
}
