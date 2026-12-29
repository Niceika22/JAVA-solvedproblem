package method;
class student2{
	private int age;
	public void setage(int age) {
		this.age=age;
	}
	public int getage() {
		return age;
	}
}

public class geterAndSeter {

	public static void main(String[] args) {
		student2 s=new student2();
		s.setage(20);
		System.out.println(s.getage());
		

	}

}
