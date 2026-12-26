package array;

public class DifferenceBetweenHighestAndLowest {

	public static void main(String[] args) {
		int arr[] = {85, 32, 90, 45, 67, 28, 75};
		int n=0;
		int max=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(max<arr[i]) {
				max=arr[i];
			}else if(min>arr[i]) {
				min=arr[i];
			}
		}
		System.out.println("difference : "+(max-min));

	}

}
