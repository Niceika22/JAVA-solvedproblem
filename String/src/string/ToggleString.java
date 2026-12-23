package string;
import java.util.*;

public class ToggleString {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.print("Enter a string : ");
		String s=input.nextLine();
		String result="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isLowerCase(ch)) {
				result+=Character.toUpperCase(ch);
			}else if(Character.isUpperCase(ch)) {
				result+=Character.toLowerCase(ch);
			}else {
				result+=ch;
			}
		}
		System.out.println(result);

	}

}
