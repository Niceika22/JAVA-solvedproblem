package loops;

public class HalfDiamondStarPattern {

	public static void main(String[] args) {
		for(int i=1;i<=4;i++) {
			
			for(int k=1;k<=i;k++) {
				System.out.print("*" );
			}
			System.out.println();
		}for(int i=3;i>=1;i--) {
			
			for(int k=1;k<=i;k++) {
				System.out.print("*" );
			}
			System.out.println();
		}

	}

}
