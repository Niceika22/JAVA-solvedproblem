package string;

public class ToggleString {

	public static void main(String[] args) {
		String s="JavA ProGraMming";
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
