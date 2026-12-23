package string;

import java.util.Scanner;

public class capitalise {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter string : ");
		String s=input.nextLine();
		String result="";
		String a[]=s.split(" ");
		for(int i=0;i<a.length;i++) {
			String word=a[i];
			for(int j=0;j<word.length();j++) {
				char ch=word.charAt(j);
				if(j==0||j==word.length()-1) {
					result+=Character.toUpperCase(ch);
				}
				else {
					result+=ch;
				}
			}
			
		}
		System.out.println("Result : "+result);

	}

}
