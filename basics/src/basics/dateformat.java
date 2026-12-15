package basics;
import java.util.*;

public class dateformat {

	public static void main(String[] args) {
		Scanner  input=new Scanner(System.in);
		String date=input.nextLine();
		String[] d=date.split("/");
		int day=Integer.parseInt(d[0]);
		int month=Integer.parseInt(d[1]);
		int year=Integer.parseInt(d[2]);
		if(month>=1 && month<=12 && day>=1 && day<=31) {
			if(month==2) {
				int max=28;
				if((year%400==0)||(year%4==0 && year%100!=0)) {
					max=29;
					if(day<=max) {
						System.out.println("valid date");
					}else {
						System.out.println("invalid date");
					}
				}
			}
			else if(month==4 || month==6 ||month==9||month==11) {
				int max=30;
				if(day<=max) {
					System.out.println("valid date");
				}else {
					System.out.println("invalid date");
				}
			}else {
				System.out.println("valid date");
			}
		}
		else {
			System.out.println("invalid date");
		}

	}

}
