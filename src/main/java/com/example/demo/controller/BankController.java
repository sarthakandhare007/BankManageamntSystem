package com.example.demo.controller;

import java.util.List;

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
	
	
	@GetMapping("/Bank")
	public String getAllBank(Model model) {
		
		model.addAttribute("Bank",bankService.getAll());
		
		return "Bank";
		
		
		
	}
	

	
	
	
	@GetMapping("/addBank")
	public String addBank(Model model) {

	    Bank bank = new Bank();

	    model.addAttribute("bank", bank);

	    return "add-bank";
	}
	
	
	
	
	
	@PostMapping("/savebank")
	public String saveBank(@ModelAttribute Bank bank) {
		
		bankService.addBank(bank);
		
		return "redirect:/Bank";
		
		
	}
	
	
	
	
	
}
