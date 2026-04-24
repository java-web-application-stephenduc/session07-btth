package com.re.voucher.controller.impl;

import com.re.voucher.controller.VoucherController;
import com.re.voucher.model.Voucher;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class VoucherControllerImpl implements VoucherController {

    @GetMapping("/merchant/voucher/add")
    public String addVoucher(Model model) {
        Voucher newVoucher = new Voucher();
        model.addAttribute("voucher", newVoucher);
        return "voucher-add";
    }

    @PostMapping("/merchant/voucher/save")
    public String saveVoucher(Voucher voucher) {
        System.out.println("Voucher Code: " + voucher.getVoucherCode());
        System.out.println("Discount Amount: " + voucher.getDiscountAmount());
        System.out.println("Active: " + voucher.isActive());
        return "success";
    }
}
