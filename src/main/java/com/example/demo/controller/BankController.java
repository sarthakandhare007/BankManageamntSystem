
package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Bank;
import com.example.demo.service.BankService;

@Controller
public class BankController {

    @Autowired
    BankService bankService;

    // Get All Banks
    @GetMapping("/bank")
    public String getAll(Model model) {

        model.addAttribute("Bank", bankService.getAllBank());

        return "Bank";
    }

    // Add Bank Form
    @GetMapping("/addbank")
    public String addbankname(Model model) {

        Bank bank = new Bank();

        model.addAttribute("bank", bank);

        return "add-bank";
    }

    // Save Bank
    @PostMapping("/savebank")
    public String saveBank(@ModelAttribute Bank bank) {

        bankService.addBank(bank);

        return "redirect:/bank";
    }

    // Get Bank By ID
    @GetMapping("/bank/{id}")
    public String getBankById(@PathVariable Integer id, Model model) {

        Bank bank = bankService.getBankById(id);

        if (bank == null) {
            return "redirect:/bank";
        }

        model.addAttribute("bank", bank);

        return "bank-details";
    }
}
