package digit;
import java.util.*;

public class SumOfFactorial {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int n=input.nextInt();
		int factorial=1;
		int sum=0;
		System.out.println("Enter the numbers:");
		for(int i=1;i<=n;i++) {
			int a_i=input.nextInt();
			
			factorial=factorial*a_i;
			sum=sum+factorial;
			
		}
		System.out.println(sum);
		

	}

}
