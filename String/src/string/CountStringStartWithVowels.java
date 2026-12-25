package string;
import java.util.*;

public class CountStringStartWithVowels {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		String s[]= {"Apple", "Banana", "Orange", "Elephant", "Grapes"};
		int count=0;
		for(int i=0;i<s.length;i++) {
			char ch=Character.toLowerCase(s[i].charAt(0));
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
				count++;
			}
			
		}
		System.out.println("count : "+count);

	}

}
