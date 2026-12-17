package array;
import java.util.*;
public class ProductOfElements {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("enter n :");
		int n=input.nextInt();
		int arr[]=new int[n];
		int product=1;
		for(int i=0;i<arr.length;i++) {
			arr[i]=input.nextInt();
			product=product*arr[i];
		}
		System.out.println("Product : "+product);

	}

}
