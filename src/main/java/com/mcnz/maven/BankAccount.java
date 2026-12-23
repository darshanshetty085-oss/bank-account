package com.mcnz.maven;

public class BankAccount {

	private long balance;
	
	public BankAccount(long balance) {
		System.out.println("=========BankAccount constructor=========");
		System.out.println("current balance----::"+balance);
		this.balance=balance;
		
	}
	public long depositAmount(long Amount) {
		if(Amount<=0) {
		System.out.println("Invalid Amount");	
		}
		balance=this.balance+ Amount;
		return balance;
		
	}
	public void withdrawAmount(long Amount) {
		if(Amount<=0) {
			throw new IllegalArgumentException("insufficient balance");
			
			
		}
		System.out.println("withdraw amount is ::"+Amount);
		balance -=Amount ;
		
	}
	public long checkBalance() {
	    System.out.println("current balance is ::" + this.balance);
	    return this.balance;
	}
	
	public static void main(String args[]) {
		BankAccount bank = new BankAccount(40000);
		
		bank.depositAmount(2000);
		
		bank.checkBalance();
		
		
		
		
	}
}