package com.example.java5cunghahomhinh.de2.controller;

import com.example.java5cunghahomhinh.de2.model.DonHang;
import com.example.java5cunghahomhinh.de2.model.SanPham;
import com.example.java5cunghahomhinh.de2.service.DonHangService;
import com.example.java5cunghahomhinh.de2.service.SanPhamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/donhang")
public class DonHangController {
    @Autowired
    DonHangService donHangService;

    @Autowired
    SanPhamService sanPhamService;

    @ModelAttribute("listSanPham")
    public List<SanPham> getListSanPham(){
        return sanPhamService.getAll();
    }

    @GetMapping("/hien-thi")
    public String hienThi(Model model, @ModelAttribute("dh") DonHang donHang){
        model.addAttribute("listDonHang",donHangService.getAll());
        return "/de2/hienThi";
    }

    @GetMapping("/xoa")
    public String xoa(@RequestParam("id") Integer id){
        donHangService.deleteDonHang(id);
        return "redirect:/donhang/hien-thi";
    }

    @PostMapping("/them")
    public String them(Model model, @ModelAttribute("dh") @Valid DonHang donHang, Errors errors){
        if(errors.hasErrors()){
            model.addAttribute("listDonHang",donHangService.getAll());
            return "/de2/hienThi";
        }
        donHangService.addDonHang(donHang);
        return "redirect:/donhang/hien-thi";
    }

    @GetMapping("/viewUpdate/{id}")
    public String viewUpdate(@PathVariable("id") Integer id, Model model){
        model.addAttribute("donHang", donHangService.getDonHangByID(id));
        return "/de2/viewUpdate";
    }

    @PostMapping("/sua")
    public String sua(DonHang donHang){
        donHangService.addDonHang(donHang);
        return "redirect:/donhang/hien-thi";
    }

    @GetMapping("/timKiem")
    public String timKiem(@RequestParam("search") String search, Model model){
        model.addAttribute("listDonHang", donHangService.getDonHangByName(search));
        model.addAttribute("dh", new DonHang());
        return "/de2/hienThi";
    }


    @GetMapping("/phanTrang")
    public String phanTrang(@RequestParam(name = "page", defaultValue = "0", required = false) Integer page, Model model){
        int pageSize = 2;
        Pageable pageable = PageRequest.of(page, pageSize);
        model.addAttribute("listDonHang", donHangService.phanTrang(pageable));
        return "/de2/phanTrang";
    }







}
