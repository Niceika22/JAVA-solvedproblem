package array;
import java.util.*;

import java.util.Scanner;

public class SumOfArray {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int arr[]= {10,20,30,40,50};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
			
		}
		System.out.println("Sum = "+sum);

	}

}
