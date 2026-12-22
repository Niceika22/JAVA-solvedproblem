package string;
import java.util.regex.*;

public class ExtractNumberFromSentense {

	public static void main(String[] args) {
		String s="Java12 programming 26 learn";
		Pattern p=Pattern.compile("[0-9]+");
		Matcher m=p.matcher(s);
		while(m.find()) {
			System.out.println(m.group());
		}

	}

}
