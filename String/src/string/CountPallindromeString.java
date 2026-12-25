package string;

public class CountPallindromeString {

	public static void main(String[] args) {
		String a[] = {"madam", "hello", "level", "java", "radar"};
		int count=0;
		for(int i=0;i<a.length;i++) {
			String rev="";
			for(int j=a[i].length()-1;j>=0;j--) {
				rev=rev+a[i].charAt(j);
			}
			if(a[i].equals(rev)) {
				count++;
			}
		}
		System.out.println("count : "+count);

	}

}
