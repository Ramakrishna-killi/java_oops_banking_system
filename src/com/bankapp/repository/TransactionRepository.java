package com.bankapp.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.bankapp.config.DbConnection;

public class TransactionRepository {
	public void saveTransaction(int accountId, String type, double amount) throws Exception {
		Connection con = DbConnection.getConnection();
		PreparedStatement ps = con.prepareStatement("INSERT INTO transactions(account_id,type,amount) VALUES (?,?,?)");
		ps.setInt(1, accountId);
		ps.setString(2, type);
		ps.setDouble(3, amount);
		ps.executeUpdate();
	}
}
