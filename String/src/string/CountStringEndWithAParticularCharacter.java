package string;

public class CountStringEndWithAParticularCharacter {

	public static void main(String[] args) {
		String s[]= {"Apple", "Banana", "Orange", "Elephant", "Grapes"};
		char find='e';
		int count=0;
		for(int i=0;i<s.length;i++) {
			int n=s[i].length();
			if(find==s[i].charAt(n-1)) {
				count++;
			}
			
		}
		System.out.println("count : "+count);

	}

}
