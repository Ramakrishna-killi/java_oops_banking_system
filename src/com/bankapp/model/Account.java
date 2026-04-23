package com.bankapp.model;

public abstract class Account {
	protected int id;
	protected double balance;

	public Account(int id, double balance) {
		if (balance < 0)
			throw new IllegalArgumentException("Invalid balance");
		this.id = id;
		this.balance = balance;
	}

	public abstract void withdraw(double amount);

	public void deposit(double amount) {
		if (amount < 0)
			throw new IllegalArgumentException("Invalid Amount");
		balance += amount;

	}

	public double getBalance() {
		return balance;
	}

	public int getId() {
		return id;
	}
}
