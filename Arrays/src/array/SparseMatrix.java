package array;

public class SparseMatrix {

	public static void main(String[] args) {
		int arr[][] = {
	            {0, 0, 3},
	            {0, 0, 0},
	            {4, 0, 0}
	        };

	        int zero = 0;
	        int total = 0;

	        for (int i = 0; i < 3; i++) {
	            for (int j = 0; j < 3; j++) {
	                //total++;

	                if (arr[i][j] == 0) {
	                    zero++;
	                }else {
	                	total++;
	                }
	            }
	        }

	        if (zero > total ) {
	            System.out.println("Sparse Matrix");
	        } else {
	            System.out.println("Not a Sparse Matrix");
	        }

	}

}
