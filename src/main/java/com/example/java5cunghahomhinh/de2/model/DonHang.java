package com.example.java5cunghahomhinh.de2.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "don_hang")
public class DonHang {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Tên khách hàng không được trống")
    @Column(name = "ten_khach_hang")
    private String tenKhachHang;

    @NotNull(message = "Số lượng đặt không được trống")
    @Min(value = 10, message = "Số lượng người đặt phải lớn hơn hoặc bằng 10")
    @Column(name = "so_luong_dat")
    private Integer soLuongDat;

    @NotNull(message = "Vui lòng chọn trạng thái")
    @Column(name = "trang_thai")
    private Boolean trangThai;

    @NotNull(message = "Vui lòng chọn sản phẩm")
    @ManyToOne
    @JoinColumn(name = "id_san_pham", referencedColumnName = "id")
    private SanPham sanPham;
}