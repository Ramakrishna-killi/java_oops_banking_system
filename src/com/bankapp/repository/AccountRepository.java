package com.bankapp.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bankapp.config.DbConnection;

public class AccountRepository {

	public double getBalance(int accountId) throws Exception {
		Connection con = DbConnection.getConnection();
		PreparedStatement ps = con.prepareStatement("SELECT balance FROM accounts WHERE id=?");
		ps.setInt(1, accountId);
		ResultSet rs = ps.executeQuery();
		if (rs.next()) {
			return rs.getDouble("balance");
		}
		throw new RuntimeException("Account not found");
	}

	public void updateBalance(int accontId, double newBalance) throws Exception {
		Connection con = DbConnection.getConnection();
		PreparedStatement ps = con.prepareStatement("UPDATE accounts SET balance=? WHERE id=?");
		ps.setDouble(1, newBalance);
		ps.setDouble(2, accontId);

		ps.executeUpdate();
	}

	public int createAccount(String type, double balance) throws Exception {
		Connection con = DbConnection.getConnection();
		PreparedStatement ps = con.prepareStatement("INSERT INTO accounts(type,balance) VALUES (?,?)",
				PreparedStatement.RETURN_GENERATED_KEYS);
		ps.setString(1, type);
		ps.setDouble(2, balance);

		ps.executeUpdate();

		ResultSet rs = ps.getGeneratedKeys();

		if (rs.next()) {
			return rs.getInt(1);
		}

		throw new RuntimeException("Account Creation Failed.");

	}
}
