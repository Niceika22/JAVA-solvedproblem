package string;

public class longestAndShortestString {

	public static void main(String[] args) {
		String a[] = {"Java", "Python", "C", "JavaScript"};
		String shortest=a[0];
		String longest=a[0];
		for(int i=1;i<a.length;i++) {
			if(a[i].length()> longest.length()) {
				longest=a[i];
			}
			else if(a[i].length()<shortest.length()) {
				shortest=a[i];
			}
		}
		System.out.println("shortest : "+shortest);
		System.out.println("longest : "+longest);

	}

}
