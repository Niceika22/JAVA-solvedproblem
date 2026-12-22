package string;

public class CountSpecialCharacter {

	public static void main(String[] args) {
		String s="Hello@123";
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch)) {
				count++;
			}
		}
		System.out.println(count);

	}

}
