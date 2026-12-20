package array;

public class CheckMatrixAreEqual {

	public static void main(String[] args) {
		int a[][]= {{1,2},{3,4}};
		int b[][]= {{1,2},{3,4}};
		boolean equal=true;
		for(int i=0;i<2;i++) {
			for(int j=0;j<2;j++) {
				if(a[i][j]!=b[i][j]) {
					equal=false;
					break;
				}
			}
		}
		if(equal) {
			System.out.println("equal");
		}else {
			System.out.println("not equal");
		}

	}

}
