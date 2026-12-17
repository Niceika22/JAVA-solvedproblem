package array;
import java.util.*;

public class AverageOfArray {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter n:");
		int n=input.nextInt();
		int arr[]=new int[n];
		int sum=0;
		float avg=0;
		for(int i=0;i<arr.length;i++) {
			arr[i]=input.nextInt();
			sum=sum+arr[i];
		}
		avg=(float)sum/n;
		System.out.println(avg);
	}

}
