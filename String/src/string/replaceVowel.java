package string;
import java.util.*;
import java.util.regex.*;

public class replaceVowel {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		String s=input.nextLine();
		String result=s.replaceAll("[aeiouAEIOU]", "\\$");//without \\ error occurs
		System.out.println(result);

	}

}
