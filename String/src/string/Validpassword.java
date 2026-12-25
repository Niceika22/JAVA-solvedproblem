package string;
import java.util.*;
import java.util.regex.*;

public class Validpassword {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter password :");
		String password=input.nextLine();
		if(password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@!#$%&+_=^]).{8,}")) {//?= - positive look ahead-atleast one condition is true , .-any character,*-zero or more characters
			System.out.println("Valid ");
		}else {
			System.out.println("InValid");
		}
		

	}

}
