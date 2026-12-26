package array;
import java.util.*;

public class CalculateAverageMark {

	public static void main(String[] args) {
		int arr[] = {85, 32, 90, 45, 67, 28, 75};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
			
		}
		double avg=(double)sum/arr.length;
		System.out.printf("average : %.2f ",avg);
	}

}
