package array;

public class SecondHighestMark {

	public static void main(String[] args) {
		int arr[] = {85, 32, 90, 45, 67, 28, 75};
		int max=Integer.MIN_VALUE;
		int max2=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max2=max;
				max=arr[i];
			}else if(max2<arr[i] && arr[i]!=max) {
				max2=arr[i];
			}
		}
		System.out.println("Second highest mark : "+max2);

	}

}
