package array;
import java.util.*;

import java.util.Scanner;

public class MaximumOfArray {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int arr[]= {10,50,20,80,30};
		int max=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			
			if(max<arr[i]) {
				
				max=arr[i];
				
			}
			
		}
		System.out.println("max = "+max);
		

	}

}
