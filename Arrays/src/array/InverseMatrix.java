package array;

public class InverseMatrix {
	public static void main(String[] args) {
		/* double a=1,b=2;
		 * double c=3,d=4;
		 * double det=(a*d)-(b*c);
		 * if(det==0) {
			System.out.println("not exist");
		}else{
		    System.out.println(d/det+" "+(-b/det));
		    System.out.println(-c/det+" "+(a/det));
		}
		
		  */
		double arr[][]= {{1,2},{3,4}};
		double det=arr[0][0]*arr[1][1]-arr[0][1]*arr[1][0];
		if(det==0) {
			System.out.println("not exist");
		}else {
			double arr2[][]=new double[2][2];
			arr2[0][0]=arr[1][1]/det;
			arr2[0][1]=-arr[0][1]/det;
			arr2[1][0]=-arr[1][0]/det;
			arr2[1][1]=arr[0][0]/det;
			for(int i=0;i<2;i++) {
				for(int j=0;j<2;j++) {
					System.out.print(arr2[i][j]+" ");
				}
				System.out.println();
			}
		}
		
	}

}
