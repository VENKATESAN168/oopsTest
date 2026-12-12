package corejava;

public class BankAccount6 {
    int accountnumber;
    String holdername;
    double balance;
    BankAccount6(int accountNumber, String holderName, double balance) {
        this.accountnumber = accountnumber;
        this.holdername = holdername;
        this.balance = balance;
    }

    void deposit(double amount)
    {
    	balance=balance+amount;
    	System.out.println(balance);
    }
    void displayBalance()
    {
     
		System.out.println("Account Number: " + accountnumber);
        System.out.println("Holder Name: " + holdername);
        System.out.println("Balance: " + balance);
    }
    public static void main(String[] args) {

        BankAccount6 obj = new BankAccount6(101, "Venky", 5000);

        obj.deposit(2000);
        obj.displayBalance();
    }
  }
     

