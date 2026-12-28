package method;

public class Pallindrome {
	static void pallindrome(int n){
		int original=n;
		int rev=0;
		while(n!=0) {
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		if(rev==original) {
			System.out.println("pallindrome");
		}else {
			System.out.println("Not pallindrome");
		}
	}

	public static void main(String[] args) {
		pallindrome(121);
		pallindrome(1234);

	}

}
