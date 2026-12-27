package array;

public class ChechDiagonalMatrix {

	public static void main(String[] args) {
		int a[][] = {
			    {1, 0, 0},
			    {0, 5, 0},
			    {0, 0, 8}
			};
		boolean result=true;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				if(i==j && a[i][j]==0) {
					result=false;
				}else if(i!=j && a[i][j]!=0) {
					result=false;
				}
			}
		}
		if(result) {
			System.out.println("Diagonal matrix");
		}else {
			System.out.println("Not a diagonal matrix");
		}

	}

}
