package array;

public class PercentMarkAboveSeventyfive {

	public static void main(String[] args) {
		int arr[] = {85, 32, 90, 45, 67, 28, 75};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>75) {
				count++;
			}
		}
		double percent=(double)count/arr.length*100;
		System.out.printf("Percentage : %.2f",percent);
		

	}

}
