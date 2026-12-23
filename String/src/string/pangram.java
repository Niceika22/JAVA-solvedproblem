package string;
import java.util.*;

public class pangram {

	public static void main(String[] args) {
		// the quick brown fox jumps over the lazy dog
		Scanner input=new Scanner(System.in);
		System.out.println("Enter a sentence : ");
		String s=input.nextLine();
		s=s.toLowerCase();
		boolean result=true;
		for(char ch='a';ch<='z';ch++) {
			if(s.indexOf(ch)==-1) {
				result=false;
				break;
			}
		}
		if(result) {
			System.out.println("Pangram");
		}else {
			System.out.println("Not Pangram");
		}
	}

}
