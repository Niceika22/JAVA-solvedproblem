package method;
class student1{
	private int rollno;
	private String name;
	public void setdata(int r,String n) {
		rollno=r;
		name=n;
	}
	public void display() {
		System.out.println("roll no: "+rollno);
		System.out.println("name: "+name);
	}
}

public class setData {

	public static void main(String[] args) {
		student1 s=new student1();
		s.setdata(100,"abi");
		s.display();
		

	}

}
