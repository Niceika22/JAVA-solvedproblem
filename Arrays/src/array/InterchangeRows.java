package array;

public class InterchangeRows {

	public static void main(String[] args) {
		int arr[][]= {{1,2},{3,4}};
		
			for(int j=0;j<2;j++) {
				int temp=arr[0][j];
				arr[0][j]=arr[1][j];
				arr[1][j]=temp;
			}
		
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}

}
