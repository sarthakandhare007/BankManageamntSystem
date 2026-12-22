package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Bank;
import com.example.demo.interfaces.IBank;
import com.example.demo.repository.BankRepository;

@Service
public class BankService implements IBank{

	@Autowired
	BankRepository bankRepository;
	
	
	@Override
	public List<Bank> getAll() {
		
	return	bankRepository.findAll();
		
		
		
	}


	@Override
	public void addBank(Bank bank) {
		
		bankRepository.save(bank);
		
	}

}
