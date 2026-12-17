package array;
import java.util.*;

public class EvenOddCount {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("enter n :");
		int n=input.nextInt();
		int arr[]=new int[n];
		int evencount=0;
		int oddcount=0;
		for(int i=0;i<arr.length;i++) {
			arr[i]=input.nextInt();
			if(arr[i]%2==0) {
				evencount++;
			}else {
				oddcount++;
			}
		}
		System.out.println("Even count = "+evencount);
		System.out.println("Odd count = "+oddcount);
		

	}

}
