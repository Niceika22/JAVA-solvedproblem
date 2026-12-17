package array;

public class ThirdLargestElement {

	public static void main(String[] args) {
		int arr[]= {10,30,80,40,20};
		int max=Integer.MIN_VALUE;
		int max2=Integer.MIN_VALUE;
		int max3=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			if(max<arr[i]) {
				max3=max2;
				max2=max;
				max=arr[i];
			}else if(max2<arr[i] && max!=arr[i]) {
				max3=max2;
				max2=arr[i];
			}
			else if(max3<arr[i]&& arr[i]<max && arr[i]<max2) {
				max3=arr[i];
			}
		}
		System.out.println("third maximum : "+max3);

	}

}
