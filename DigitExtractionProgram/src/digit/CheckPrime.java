package digit;
import java.util.*;

public class CheckPrime {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int n=input.nextInt();
		boolean isprime=true;
		
			if(n<=1) {
				isprime=false;
			}else {
				for(int i=2;i<n;i++) {
					if(n%i==0) {
						isprime=false;
						break;
					}
				}
			}
			if(isprime) {
				System.out.println("prime");
			}else {
				System.out.println("not a prime");
			}
	}

}
