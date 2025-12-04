package com.travelmate.backend.controller;

import com.travelmate.backend.entity.BankAccount;
import com.travelmate.backend.service.BankAccountService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/bank")
public class AdminBankController {

    private final BankAccountService bankService;

    public AdminBankController(BankAccountService bankService) {
        this.bankService = bankService;
    }

    @GetMapping
    public String bankPage(Model model) {
        model.addAttribute("account", bankService.getActiveAccount());
        return "admin/bank-account";
    }

    @PostMapping("/save")
    public String saveBankDetails(BankAccount account) {
        bankService.save(account);
        return "redirect:/admin/bank?success";
    }
}
