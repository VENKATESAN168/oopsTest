package Multithread;

	class BankAccount {

	    int balance = 5000;

	    synchronized void withdraw(int amount) {

	        System.out.println(
	            Thread.currentThread().getName()
	            + " is trying to withdraw " + amount
	        );

	        if (balance >= amount) {

	            System.out.println("Withdrawal successful");

	            balance = balance - amount;

	            System.out.println("Remaining balance: " + balance);

	        } else {

	            System.out.println("Insufficient balance");
	        }
	    }
	}



