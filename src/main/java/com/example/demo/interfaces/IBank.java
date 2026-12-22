package com.example.demo.interfaces;

import java.util.List;

import com.example.demo.entity.Bank;

public interface IBank {
	
	List<Bank> getAll();
	
	public void addBank(Bank bank);

}
