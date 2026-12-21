package string;

public class StringImmutable {

	public static void main(String[] args) {
		//String s="Programming";
		//s=s.concat("world");
		//System.out.println(s.length());
		//System.out.println(s.charAt(0));
		//System.out.println(s.substring(3));
		//System.out.println(s.substring(0,7));
		//System.out.println(s.indexOf('g')); //return the index of the char in the string
		//System.out.println(s.indexOf('z')); //it gives the output as -1 if it not in the given string
		
		String s="java,python,c,sql";
		String arr[]=s.split(" ");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
			
		}
		
	}

}
