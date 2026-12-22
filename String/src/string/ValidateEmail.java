package string;
import java.util.*;
import java.util.regex.*;

import java.util.Scanner;

public class ValidateEmail {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter mail :");
		String mail=input.nextLine();
		if(mail.matches("[a-z0-9]+@[a-z0-9]+\\.+[a-z]{2,}")) {//._%+- these are all allowed special characters
			System.out.println("Valid ");
		}else {
			System.out.println("InValid");
		}

	}

}
