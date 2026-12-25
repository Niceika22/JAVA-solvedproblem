package string;

public class SearchAParticularString {

	public static void main(String[] args) {
		String a[] = {"Java", "Python", "C", "HTML"};
		String search = "Python";
		boolean found=false;
		for(int i=0;i<a.length;i++) {
			if(a[i].equals(search)) {
				found=true;
				break;
			}
		}
		if(found) {
			System.out.println("Found");
			
		}else {
			System.out.println("Not Found");
		}

	}

}
