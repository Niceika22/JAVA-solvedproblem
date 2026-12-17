package array;
import java.util.*;

public class SecondMinimum {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int arr[]= {10,50,20,80,30};
		int min=Integer.MAX_VALUE;
		int min2=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++){
			if(min>arr[i]) {
				min2=min;
				min=arr[i];
			}else if(min<arr[i] && min2>arr[i]) {
				min2=arr[i];
			}
		}
		System.out.println("Second minimum : "+min2);

	}

}

