package string;

public class RemoveDuplicateSpace {

	public static void main(String[] args) {
		String s="Java  Programming  Learn";
		System.out.println(s.replaceAll("\\s+"," ").trim());

	}

}
