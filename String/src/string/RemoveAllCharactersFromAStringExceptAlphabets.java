package string;

public class RemoveAllCharactersFromAStringExceptAlphabets {

	public static void main(String[] args) {
		String s="Hello@123";
		System.out.println(s.replaceAll("[^a-zA-z]+", ""));

	}

}
