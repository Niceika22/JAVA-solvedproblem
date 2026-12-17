package loops;

public class HollowRectangleStarPattern {

	public static void main(String[] args) {
		for(int i=1;i<=4;i++) {
			
			for(int k=1;k<=6;k++) {
				if(k==1||i==4||k==6||i==1) {
					System.out.print("*");
				}else {
					System.out.print(" ");
				}
				
			}
			System.out.println();
			
		}

	}

}
