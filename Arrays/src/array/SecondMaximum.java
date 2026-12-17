package array;

import java.util.Scanner;

public class SecondMaximum {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int arr[]= {10,50,20,80,30};
		int max=Integer.MIN_VALUE;
		int max2=Integer.MIN_VALUE;
		for(int i=1;i<arr.length;i++) {
			
			if(max<arr[i]) {
				max2=max;
				max=arr[i];
			}else if(arr[i]>max2 && arr[i]!=max) {
				max2=arr[i];
			}
		}
		System.out.println("max2 = "+max2);
	}
}

