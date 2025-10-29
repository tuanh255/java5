package com.example.java5cunghahomhinh.de2.service;

import com.example.java5cunghahomhinh.de2.model.DonHang;
import com.example.java5cunghahomhinh.de2.repository.DonHangRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonHangService {
    @Autowired
    private DonHangRepository donHangRepository;

    // Lấy toàn bộ danh sách đơn hàng
    public List<DonHang> getAll() {
        return donHangRepository.findAll();
    }

    // Thêm đơn hàng mới
    public void addDonHang(DonHang donHang) {
        donHangRepository.save(donHang);
    }

    // Lấy đơn hàng theo ID
    public DonHang getDonHangByID(int id) {
        return donHangRepository.findById(id).orElse(null);
    }

    // Sửa thông tin đơn hàng
    public void editDonHang(DonHang donHang) {
        donHangRepository.save(donHang);
    }

    // Xóa đơn hàng
    public void deleteDonHang(Integer id) {
        donHangRepository.deleteById(id);
    }

    // Tìm kiếm đơn hàng theo tên khách hàng (có chứa từ khóa)
    public List<DonHang> getDonHangByName(String name) {
        return donHangRepository.getDonHangByTenKhachHangContaining(name);
    }

    // Phân trang danh sách đơn hàng
    public Page<DonHang> phanTrang(Pageable pageable) {
        return donHangRepository.findAll(pageable);
    }
}
