package task6;

public class Account {
	
	private int accountNum;
	private long balance;
	
	
	public Account() {
		
	}
	
	public Account(int accountNum, long balance) {
		this.accountNum = accountNum;
		this.balance = balance;
		
	}
	public Account(int accountNum) {
		this.accountNum = accountNum;
//		this.balance = balance;
		
	}
	
	public float withdraw(int amt) {
		
		if(this.balance < amt ) {
			return -1;
		} else {
			this.balance = this.balance - amt;
			return  this.balance;
		}
	}
	
	public void deposit(int amt) {
		this.balance = this.balance + amt;
		
		
	}
	public void getBalance() {
		System.out.println(this.balance);
	}
	
	
	@Override
	public String toString() {
		return "Account [accountNum=" + accountNum + ", balance=" + balance + "]";
	}

	public static void main(String[] args) {
		Account a1 = new Account(54321,100000);
		Account a2= new Account(1234);
		a1.deposit(2000);
		
		a1.withdraw(3000);
		
		System.out.println(a1);
		
	}

}
