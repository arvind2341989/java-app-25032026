package com.codegnan.app.javaapp25032026.program;

import com.codegnan.app.javaapp25032026.dao.AccountDao;
import com.codegnan.app.javaapp25032026.dao.AccountDaoImpl;
import com.codegnan.app.javaapp25032026.entity.Account;
import com.codegnan.app.javaapp25032026.entity.Kyc;

public class MainProgram {
	public static void main(String[] args) {
		AccountDao accountDao = new AccountDaoImpl();
		
		Account newAccount = new Account();
		newAccount.setAccountNumber(1001);
		newAccount.setHolderName("Akshat Kumar");
		newAccount.setType("Savings");
		
		Kyc newKyc = new Kyc();
		newKyc.setPanNumber("ABCDE1111F");
		newKyc.setAadhaarNumber("123456788765");
		
		boolean isNewAccountCreated = accountDao.saveAccount(newAccount, newKyc);
		if (isNewAccountCreated) {
			System.out.println("New account successfully created.");
		} else {
			System.out.println("Error creating new account.");
		}
	}
} 