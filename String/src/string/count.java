package string;

public class count {

	public static void main(String[] args) {
		String s="Hello@123";
		int letterCount=0;
		int digitcount=0;
		int white=0;
		int special=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(Character.isDigit(ch)) {
				digitcount++;
				
			}else if(Character.isLetter(ch)) {
				letterCount++;
			}else if(Character.isWhitespace(ch)) {
				white++;
			}else {
				special++;
			}
		}
		System.out.println("lettercount = "+letterCount);
		System.out.println("digit count = "+digitcount);
		System.out.println("white space = "+white);
		System.out.println("special character = "+special);

	}

}
