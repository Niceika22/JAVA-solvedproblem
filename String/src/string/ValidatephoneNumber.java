package string;
import java.util.*;
import java.util.regex.*;

public class ValidatephoneNumber {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter mobile number:");
		String mobile=input.nextLine();
		if(mobile.matches("[0-9]{10}")) {
			System.out.println("Valid mobile number");
		}else {
			System.out.println("InValid mobile number");
		}

	}

}
