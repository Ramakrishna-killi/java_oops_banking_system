package com.bankapp.service;

import com.bankapp.model.Account;
import com.bankapp.model.CurrentAccount;
import com.bankapp.model.SavingsAccount;
import com.bankapp.repository.AccountRepository;
import com.bankapp.repository.TransactionRepository;

public class AccountService {
	private AccountRepository accountRepo = new AccountRepository();
	private TransactionRepository transactionRepository = new TransactionRepository();

	// CREATE ACCOUNT
	public int createAccount(String type, double initialBalance) throws Exception {
		if (initialBalance < 0) {
			throw new IllegalArgumentException("Invalid initial balance.");
		}
		return accountRepo.createAccount(type, initialBalance);
	}

	// DEPOST
	public void deposit(int accountId, double amount) throws Exception {
		double balance = accountRepo.getBalance(accountId);

		Account account = new SavingsAccount(accountId, balance);
		account.deposit(amount);

		accountRepo.updateBalance(accountId, account.getBalance());
		transactionRepository.saveTransaction(accountId, "DEPOSIT", amount);

	}

	// WITHDRAW
	public void withdraw(int accountId, double amount, String type) throws Exception {
		double balance = accountRepo.getBalance(accountId);

		Account account;

		if ("SAVINGS".equalsIgnoreCase(type)) {
			account = new SavingsAccount(accountId, balance);
		} else {
			account = new CurrentAccount(accountId, balance);
		}

		account.withdraw(amount);

		accountRepo.updateBalance(accountId, balance);
		transactionRepository.saveTransaction(accountId, "WITHDRAW", amount);

	}

}
