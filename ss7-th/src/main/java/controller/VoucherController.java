package controller;

import model.Voucher;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class VoucherController {

    @ModelAttribute
    public Voucher setupVoucher() {
        return new Voucher();
    }

    @GetMapping("/merchant/voucher/add")
    public String showAddForm(Model model) {
        model.addAttribute("voucher", new Voucher());
        return "voucher-add";
    }

}