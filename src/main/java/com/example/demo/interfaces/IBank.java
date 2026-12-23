package com.example.demo.interfaces;

import java.util.List;

import com.example.demo.entity.Bank;

public interface IBank {
	
	List<Bank>getAllBank();
	
	void addBank(Bank bank);
	
	public Bank getBankById(Integer id);
	

}
