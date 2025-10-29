package com.example.java5cunghahomhinh.de3.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.br.CPF;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "dat_phong")
public class DatPhong {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "Tên khách hàng không được để trống")
    @Column(name = "ten_khach_hang")
    private String tenKhachHang;

    @NotNull(message = "Số đêm đặt không được để trống")
    @Column(name = "so_dem_dat")
    private Integer soDemDat;

    @NotNull(message = "Vui lòng chọn trạng thái")
    @Column(name = "trang_thai")
    private Boolean trangThai;

    @NotNull(message = "Vui lòng chọn phòng")
    @ManyToOne
    @JoinColumn(name = "id_phong", referencedColumnName = "id")
    private Phong phong;




}
