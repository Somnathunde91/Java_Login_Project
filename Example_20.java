package Practice_Q1;
abstract class BankAccount 
{
	{
		System.out.println("Implementing Bank Logic ");
	}
	int accountNuber ;
	int balance ;
	BankAccount(int accountNuber , int balance )
	{
		
		this.accountNuber = accountNuber ;
		this.balance = balance ;
		System.out.println("SBI BANK Server ");
		System.out.println("Account No : "+this.accountNuber+" Balance : "+this.balance);
	}
	abstract void deposit(int deposit);
	abstract void withdraw(int Withdraw);
	void displayBalance()
	{
		System.out.println("Total Balance Is "+this.balance);
	}
	}
class SavingsAccount5 extends BankAccount 
{
	{
		System.out.println("Inside Savings Account");
	}
	SavingsAccount5(int accountNuber , int balance)
	{
		super(accountNuber,balance);
	}
	void deposit(int deposit)
	{
		this.balance += deposit ;
		System.out.println("Deposite Is Successfuly Completed "+deposit);
		System.out.println("Total Balance "+this.balance);
	}
	void withdraw(int Withdraw)
	{
		if(this.balance >= 4000)
		{
			this.balance = balance - Withdraw  ;
			System.out.println("Withdraw Is Succsfuly "+balance);
		}
		else 
		{
			System.out.println("Inffusent Balance ");
		}
	}
	void displayBalance()
	{
		System.out.println("Total Balance Is "+this.balance);
	}
}
class CurrentAccount5 extends BankAccount 
{
	{
		System.out.println("Inside Current Account");
	}
	CurrentAccount5(int accountNuber , int balance)
	{
		super(accountNuber,balance);
	}
	void deposit(int deposit)
	{
		this.balance += deposit ;
		System.out.println("Deposite Is Successfuly Completed "+deposit);
		System.out.println("Total Balance "+this.balance);
	}
	void withdraw(int Withdraw)
	{
		if(this.balance >= 2000)
		{
			this.balance = balance - Withdraw  ;
			System.out.println("Withdraw Is Succsfuly "+balance);
		}
		else 
		{
			System.out.println("Inffusent Balance ");
		}
	}
	void displayBalance()
	{
		System.out.println("Total Balance Is "+this.balance);
	}
}

public class Example_20 {

	public static void main(String[] args)
	{
		BankAccount ref1 = new SavingsAccount5(717,4512);
		ref1.deposit(500);
		ref1.withdraw(2000);
		ref1.displayBalance();
		
		System.out.println("-----------------------------------");
		
		BankAccount ref2 = new CurrentAccount5(456,10000);
		ref2.deposit(5000);
		ref2.withdraw(5000);
		ref2.displayBalance();
	}

}
