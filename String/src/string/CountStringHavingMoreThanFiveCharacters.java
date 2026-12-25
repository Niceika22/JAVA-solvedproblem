package string;

public class CountStringHavingMoreThanFiveCharacters {

	public static void main(String[] args) {
		String a[] = {"Java", "Python", "C", "JavaScript"};
		int count=0;
		for(int i=0;i<a.length;i++) {
			if(a[i].length()>5) {
				count++;
			}
		}
		System.out.println("count : "+count);

	}

}
