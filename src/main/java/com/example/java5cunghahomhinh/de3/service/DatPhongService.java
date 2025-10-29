package com.example.java5cunghahomhinh.de3.service;

import com.example.java5cunghahomhinh.de3.model.DatPhong;
import com.example.java5cunghahomhinh.de3.repository.DatPhongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DatPhongService {
    @Autowired
    DatPhongRepository datPhongRepository;

    public List<DatPhong> getAll(){
        return datPhongRepository.findAll();
    }

    public void addDatPhong(DatPhong datPhong){
        datPhongRepository.save(datPhong);
    }

    public DatPhong getById(Integer id){
        return datPhongRepository.findById(id).orElse(null);
    }

    public void editDatPhong(DatPhong datPhong){
        datPhongRepository.save(datPhong);
    }

    public void deleteDatPhong(Integer id){
        datPhongRepository.deleteById(id);
    }

    public List<DatPhong> getDatPhongByName(String name){
        return datPhongRepository.getDatPhongByTenKhachHangContaining(name);
    }
    public Page<DatPhong> getDatPhongByName(Pageable pageable){
        return datPhongRepository.findAll(pageable);
    }

    public List<DatPhong> sapXepGiamDan(){
        return datPhongRepository.findAllByOrderBySoDemDatDesc();
    }


}
