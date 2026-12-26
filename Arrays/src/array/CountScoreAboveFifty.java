package array;

public class CountScoreAboveFifty {

	public static void main(String[] args) {
		int arr[] = {85, 32, 90, 45, 67, 28, 75};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>50) {
				count++;
			}
		}
		System.out.println("Count : "+count);

	}

}
