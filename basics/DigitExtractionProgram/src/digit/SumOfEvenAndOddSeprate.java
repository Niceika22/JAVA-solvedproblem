package digit;
import java.util.*;

public class SumOfEvenAndOddSeprate {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int n=input.nextInt();
		int oddsum=0;
		int evensum=0;
		for(int i=0;i<=n;i++) {
			
			if(i%2==0) {
				evensum=evensum+i;
			}else {
				oddsum=oddsum+i;
			}
			
		}
		System.out.println("oddsum = "+oddsum);
		System.out.println("evensum = "+evensum);

	}

}
