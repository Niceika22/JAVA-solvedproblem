package string;

public class RemovespecialCharacters {

	public static void main(String[] args) {
		String s="Hello@123#Java";
		String result=s.replaceAll("[^a-zA-Z0-9]","");//^-refers to not 
		System.out.println(result);

	}

}
