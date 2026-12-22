package string;
import java.util.*;
import java.util.regex.*;

public class SumOfNumbersInAString {

	public static void main(String[] args) {
		String s="Java12 programming 26 learn 35";
		Pattern p=Pattern.compile("[0-9]+");
		Matcher m=p.matcher(s);
		int sum=0;
		while(m.find()) {
			int num=Integer.parseInt(m.group());
			sum=sum+num;
		}
		System.out.println(sum);
		

	}

}
