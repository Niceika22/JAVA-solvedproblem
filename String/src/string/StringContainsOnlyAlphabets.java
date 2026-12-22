package string;

public class StringContainsOnlyAlphabets {

	public static void main(String[] args) {
		String s="apple";// if apple2 - it returns false
		System.out.println(s.matches("[a-zA-Z]+")); //.matches() - used to compare the whole string that follows the mentioned regex

	}

}
