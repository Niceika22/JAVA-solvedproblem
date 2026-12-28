package method;

public class sumofElementsInAArray {
	static int calculateSum(int a[]) {
		int sum=0;
		for(int i=0;i<a.length;i++) {
			sum+=a[i];
		}
		return sum;
		
	}

	public static void main(String[] args) {
		int a[]= {1,2,3,4,5};
		int result= calculateSum(a);
		System.out.println(result);
		

	}

}
