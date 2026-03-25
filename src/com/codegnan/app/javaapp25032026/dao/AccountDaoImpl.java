package com.codegnan.app.javaapp25032026.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Map;

import com.codegnan.app.javaapp25032026.entity.Account;
import com.codegnan.app.javaapp25032026.entity.Kyc;

public class AccountDaoImpl implements AccountDao {

	@Override
	public Account getAccountByAccountNumber(int accountNumber) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Kyc getAccountKycByAccountNumber(int accountNumber) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Map<Account, Kyc> getAccountAndKycByAccountNumber(int accountNumber) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Map<Account, Kyc> getAllAccountsAndKycs() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Account> getAllAccounts() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Kyc> getAllKycs() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean saveAccount(Account account, Kyc kyc) {
		boolean isSaved = false;
		
		Connection connection = null;
		Statement statement = null;
		
		try {
			connection = DatabaseUtility.createConnection();
			statement = DatabaseUtility.createStatement(connection);
			
			String accountInsertSql = "INSERT INTO account(account_number, holder_name, type) VALUES";
			accountInsertSql += "(" + account.getAccountNumber() + ", '" + account.getHolderName() + "', '" + account.getType() + "')";
			
			int numOfRowsAffected = statement.executeUpdate(accountInsertSql, Statement.RETURN_GENERATED_KEYS);
			if (numOfRowsAffected != 0) {
				ResultSet resultSet = statement.getGeneratedKeys();
				resultSet.next();
				int account_id = resultSet.getInt(1);
				
				kyc.setAccountId(account_id);
				
				String kycInsertSql = "INSERT INTO kyc(account_id, pan_number, aadhaar_number) VALUES";
				kycInsertSql += "(" + kyc.getAccountId() + ", '" + kyc.getPanNumber() + "', '" + kyc.getAadhaarNumber() + "')";
				
				numOfRowsAffected = statement.executeUpdate(kycInsertSql);
				
				if (numOfRowsAffected != 0) {
					isSaved = true;
				}
			}
		} catch (SQLException sqlEx) {
			sqlEx.printStackTrace();
		} finally {
			DatabaseUtility.closeStatement(statement);
			DatabaseUtility.closeConnection(connection);
		}
		
		return isSaved;
	}

	@Override
	public boolean updatePanInformationByAccountNumber(int accountNumber, String panNumber) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateAadhaarInformationByAccountNumber(int accountNumber, String aadhaarNumber) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateKycInformationByAccountNumber(int accountNumber, String panNumber, String aadhaarNumber) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateAccountNumber(int existingAccountNumber, int newAccountNumber) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean removeAccount(int accountNumber) {
		// TODO Auto-generated method stub
		return false;
	}
}