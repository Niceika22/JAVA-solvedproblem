package string;
import java.util.*;

public class removeBracketsFromAnAlgebricExperession {

	public static void main(String[] args) {
		Scanner input=new Scanner(System.in);
		System.out.println("Enter Expression : ");
		String s=input.nextLine();
		String result=s.replaceAll("[(){}\\[\\]]", "");
		System.out.println("result : "+result);

	}

}
