package com.bankapp.main;

import com.bankapp.service.AccountService;

public class Main {

	public static void main(String[] args) throws Exception {
		AccountService service = new AccountService();

		// create account
		int accountId = service.createAccount("SAVINGS", 1000);

		// deposit
		service.deposit(1, 1000);

		// withdraw
		service.withdraw(1, 500, "SAVINGS");

		System.out.println("Operations Completed");

	}

}
