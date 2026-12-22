package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Bank {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer acc_no;
	String name;
	Double balance;
	@Override
	public String toString() {
		return "Bank [acc_no=" + acc_no + ", name=" + name + ", balance=" + balance + "]";
	}
	public Bank(Integer acc_no, String name, Double balance) {
		super();
		this.acc_no = acc_no;
		this.name = name;
		this.balance = balance;
	}
	public Bank() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Integer getAcc_no() {
		return acc_no;
	}
	public void setAcc_no(Integer acc_no) {
		this.acc_no = acc_no;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getBalance() {
		return balance;
	}
	public void setBalance(Double balance) {
		this.balance = balance;
	}
	
	
	
	

}
