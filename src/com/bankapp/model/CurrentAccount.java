package com.bankapp.model;

public class CurrentAccount extends Account {

	private double overdraftLimit = 5000;

	public CurrentAccount(int id, double balance) {
		super(id, balance);
	}

	@Override
	public void withdraw(double amount) {
		if (amount > balance + overdraftLimit) {
			throw new RuntimeException("Overdraft limit exceeded");
		}
		balance -= amount;
	}

}
