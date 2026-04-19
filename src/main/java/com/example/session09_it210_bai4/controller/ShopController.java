package com.example.session09_it210_bai4.controller;

import com.example.session09_it210_bai4.model.dto.ShopDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
    @RequestMapping("/register")
@SessionAttributes("shop")
public class ShopController {
    @ModelAttribute("shop")
    public ShopDTO setUpShopForm() {
        return new ShopDTO();
    }
    @GetMapping("/step1")
    public String viewStep1(@ModelAttribute("shop") ShopDTO shop) {
        return "step1";
    }
    @PostMapping("/step2")
    public String viewStep2(@ModelAttribute("shop") ShopDTO shop) {
        return "step2";
    }

    @PostMapping("/step3")
    public String viewStep3(@ModelAttribute("shop") ShopDTO shop) {
        return "step3";
    }

    @PostMapping("/success")
    public String finishRegistration(@ModelAttribute("shop") ShopDTO shop, SessionStatus status) {
        System.out.println("Đã lưu Shop: " + shop.getShopName() + " của " + shop.getUsername());

        status.setComplete();

        return "redirect:/register/success";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }
}
