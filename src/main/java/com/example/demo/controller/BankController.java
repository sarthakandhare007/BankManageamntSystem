package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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
	
	

}
