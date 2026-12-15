package basics;
import java.util.*;

public class Triangle {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int a=input.nextInt();
		int b=input.nextInt();
		int c=input.nextInt();
		if((a+b)>c) {
			System.out.println("Triangle is possible");
		}else {
			System.out.println("Triangle is not possible");
		}

	}

}
