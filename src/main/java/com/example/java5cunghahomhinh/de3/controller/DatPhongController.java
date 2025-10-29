package com.example.java5cunghahomhinh.de3.controller;

import com.example.java5cunghahomhinh.de3.model.DatPhong;
import com.example.java5cunghahomhinh.de3.model.Phong;
import com.example.java5cunghahomhinh.de3.service.DatPhongService;
import com.example.java5cunghahomhinh.de3.service.PhongService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/datphong")
public class DatPhongController {
    @Autowired
    DatPhongService datPhongService;

    @Autowired
    PhongService phongService;

    @ModelAttribute("listPhong")
    public List<Phong> listPhong(){
        return phongService.getPhong();
    }

    @GetMapping("/hien-thi")
    public String hienThi(Model model, @ModelAttribute("dp")  DatPhong dp){
        model.addAttribute("listDatPhong",datPhongService.getAll());
        return "/de3/hienThi";
    }

    @PostMapping("/them")
    public String themDatPhong(Model model, @ModelAttribute("dp") @Valid DatPhong dp, Errors errors){
        if(errors.hasErrors()){
            model.addAttribute("listDatPhong",datPhongService.getAll());
            return "/de3/hienThi";
        }
        datPhongService.addDatPhong(dp);
        return "redirect:/datphong/hien-thi";
    }

    @GetMapping("/viewUpdate/{id}")
    public String viewUpdate(@PathVariable("id") Integer id, Model model){
        model.addAttribute("datPhong",datPhongService.getById(id));
        return "/de3/viewUpdate";
    }

    @PostMapping("/sua")
    public String suaDatPhong(DatPhong dp, Errors errors, Model model){
        if(errors.hasErrors()){
            model.addAttribute("listDatPhong",datPhongService.getAll());
            return "/de3/hienThi";
        }
        datPhongService.editDatPhong(dp);
        return "redirect:/datphong/hien-thi";
    }

    @GetMapping("/xoa")
    public String xoa(@RequestParam("id") Integer id){
        datPhongService.deleteDatPhong(id);
        return "redirect:/datphong/hien-thi";
    }

    @GetMapping("/timKiem")
    public String timKiem(@RequestParam("search") String search, Model model){
        model.addAttribute("listDatPhong",datPhongService.getDatPhongByName(search));
        return "/de3/hienThi";
    }

    @GetMapping("/phanTrang")
    public String phanTrang(@RequestParam(name = "page", defaultValue = "0", required = false) Integer page, Model model){
        int pageSize = 3;
        Pageable pageable = PageRequest.of(page, pageSize);
        model.addAttribute("listDatPhong",datPhongService.getDatPhongByName(pageable));
        return "/de3/phanTrang";
    }

    @GetMapping("/sapXep")
    public String sapXep(Model model){
        model.addAttribute("listDatPhong",datPhongService.sapXepGiamDan());
        return "/de3/hienThi";
    }


    //<a href="/donhang/sapXepGiam">Sắp xếp giảm dần ↓</a>



}
