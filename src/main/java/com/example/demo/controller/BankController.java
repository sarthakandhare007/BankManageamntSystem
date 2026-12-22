package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.entity.Bank;
import com.example.demo.service.BankService;

@Controller
public class BankController {
	
	@Autowired
	BankService bankService;

	@GetMapping("/bank")
	public String getAll(Model model) {

		model.addAttribute("Bank", bankService.getAllBank());

		return "Bank";
	
}
	@GetMapping("/addbank")
	public String addbankname(Model model) {
		
		Bank bank=new Bank();
		
		model.addAttribute("Bank",bank);
		return "add-bank";
						
				
		
	}
	
	
	@PostMapping("/saveBank")
	public String saveBank(@ModelAttribute Bank bank) {
		
		bankService.addBank(bank);
		return "redirect:/bank";
		
		
	}
	
	
	
}


