package method;
class bankaccountdetails{
	int accountno;
	String accountholder;
	int balance;
	bankaccountdetails(int n,String a,int b){
		accountno=n;
		accountholder=a;
		balance=b;
	}
	void deposite(int d) {
		balance=balance+d;
		System.out.println("amount deposited : "+d);
	}
	void withdraw(int d) {
		balance-=d;
		System.out.println("amount withdrawed : "+d);
	}
	void displayBalance() {
		System.out.println("balance : "+balance);
	}
}

public class BankAccount {

	public static void main(String[] args) {
		bankaccountdetails q=new bankaccountdetails(101,"john",500);
		q.deposite(100);
		q.withdraw(50);
		q.displayBalance();
		

	}

}
