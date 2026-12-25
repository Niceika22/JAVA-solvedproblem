package string;

public class convertAllStringsIntoUpperCase {

	public static void main(String[] args) {
		String a[] = {"java", "python", "hello"};
		for(int i=0;i<a.length;i++) {
			a[i]=a[i].toUpperCase();
			System.out.println(a[i]);
		}

	}

}
