package basics;
import java.util.*;

public class timeformat {

	public static void main(String[] args) {
		Scanner  input=new Scanner(System.in);
		String time=input.nextLine();
		String[] t=time.split(":");
		int hour=Integer.parseInt(t[0]);
		int minutes=Integer.parseInt(t[1]);
		if(hour>=0 && hour<=23 && minutes>=0 && minutes<=59) {
			System.out.println("valid time");
		}
		else {
			System.out.println("invalid time");
		}

	}

}
