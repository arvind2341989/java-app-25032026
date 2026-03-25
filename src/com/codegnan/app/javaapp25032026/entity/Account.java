package com.codegnan.app.javaapp25032026.entity;

import java.util.Objects;

public class Account {
	private int accountId;
	private int accountNumber;
	private String holderName;
	private String type;
	
	public Account() {
	}
	
	public Account(int accountId, int accountNumber, String holderName, String type) {
		this.accountId = accountId;
		this.accountNumber = accountNumber;
		this.holderName = holderName;
		this.type = type;
	}



	public int getAccountId() {
		return accountId;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public String getHolderName() {
		return holderName;
	}

	public String getType() {
		return type;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}

	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Override
	public String toString() {
		return "Account [accountId=" + accountId + ", accountNumber=" + accountNumber + ", holderName=" + holderName
				+ ", type=" + type + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Account other = (Account) obj;
		return accountId == other.accountId && accountNumber == other.accountNumber
				&& Objects.equals(holderName, other.holderName) && Objects.equals(type, other.type);
	}		
}