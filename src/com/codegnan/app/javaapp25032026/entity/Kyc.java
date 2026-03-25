package com.codegnan.app.javaapp25032026.entity;

import java.util.Objects;

public class Kyc {
	private int accountId;
	private String panNumber;
	private String aadhaarNumber;
	
	public Kyc() {
	}

	public Kyc(int accountId, String panNumber, String aadhaarNumber) {
		this.accountId = accountId;
		this.panNumber = panNumber;
		this.aadhaarNumber = aadhaarNumber;
	}

	public int getAccountId() {
		return accountId;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public String getAadhaarNumber() {
		return aadhaarNumber;
	}

	public void setAccountId(int accountId) {
		this.accountId = accountId;
	}

	public void setPanNumber(String panNumber) {
		this.panNumber = panNumber;
	}

	public void setAadhaarNumber(String aadhaarNumber) {
		this.aadhaarNumber = aadhaarNumber;
	}

	@Override
	public String toString() {
		return "Kyc [accountId=" + accountId + ", panNumber=" + panNumber + ", aadhaarNumber=" + aadhaarNumber + "]";
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Kyc other = (Kyc) obj;
		return Objects.equals(aadhaarNumber, other.aadhaarNumber) && accountId == other.accountId
				&& Objects.equals(panNumber, other.panNumber);
	}	
}