package digit;
import java.util.*;

public class AdamNumber {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int n=input.nextInt();
		int square=n*n;
		int rev=0;
		while(n>0) {
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		int rev2=0;
		int revSquare=rev*rev;
		
		while(square>0) {
			int digit=square%10;
			rev2=rev2*10+digit;
			square=square/10;
		}
		if(revSquare==rev2) {
			System.out.println("Adam Number");
		}else {
			System.out.println("Not a Adam Number");
		}

	}

}
