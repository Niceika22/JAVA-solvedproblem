package string;

import java.util.Scanner;

public class CapitalisetheFirstAndLast {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter string : ");
		String s=input.nextLine();
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(i==0 || i==s.length()-1) {
				result+=Character.toUpperCase(ch);
			}else {
				result+=ch;
			}
		}
		System.out.println("Result : "+result);
	}

}
