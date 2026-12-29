package method;

class bankaccount1 {
	private double balance;
	public double getBalance(){
		return balance;
	}
	public void deposit(double amount) {
		if(amount>0) {
			balance+=amount;
			System.out.println("Amount deposited");
		}else {
			System.out.println("invalid");
		}
	}
	public void withdraw(double amount) {
		if(amount>0 && amount<=balance) {
			balance-=amount;
			System.out.println("withdraw succesful");
		}else {
			System.out.println("insufficient balance");
		}
	}
	
	
}

public class encapsulation {

	public static void main(String[] args) {
		bankaccount1 b=new bankaccount1();
		b.deposit(1000);
		b.withdraw(2000);
		System.out.println(b.getBalance());
		

	}

}
