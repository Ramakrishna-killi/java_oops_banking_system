package com.bankapp.model;

public class SavingsAccount extends Account {

	public SavingsAccount(int id, double balance) {
		super(id, balance);
	}

	@Override
	public void withdraw(double amount) {
		if(amount > balance) {
			throw new RuntimeException("Insufficient balance");
		}
		balance -= amount;
	}

}
