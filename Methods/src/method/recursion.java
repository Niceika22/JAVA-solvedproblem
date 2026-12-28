package method;

public class recursion {
	static int factorial(int n) {
		if(n==1) {
			return 1;
		}
		return n* factorial(n-1);//recursion
	}

	public static void main(String[] args) {
		System.out.println(factorial(5));

	}

}
