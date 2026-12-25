package string;

public class FindDuplicateString {

	public static void main(String[] args) {
		String a[] = {"Java", "Python", "Java", "C", "Python"};
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<i;j++) {
				if(a[j].equals(a[i])) {
					System.out.println(a[j]);
				}
			}
		}

	}

}
