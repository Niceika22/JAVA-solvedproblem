package basics;
import java.util.*;

public class leapyear {
	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		int a=input.nextInt();
		if((a%4==0 && a%100!=0)||(a%400==0)) {
			System.out.println("Leap year");
		}else {
			System.out.println("Not a Leap year");
		}
	}

}
