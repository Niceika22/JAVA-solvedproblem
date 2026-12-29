package method;
class student3{
	int rollno;
	String name;
	static String college="Kite";
	student3(int rollno,String name){
		this.rollno=rollno;
		this.name=name;
	}
	void display() {
		System.out.println("rollno: "+rollno);
		System.out.println("name: "+name);
		System.out.println("college: "+college);
		System.out.println();
	}
}

public class StaticMember {

	public static void main(String[] args) {
		student3 s=new student3(2,"anu");
		student3 s1=new student3(3,"arun");
		s.display();
		s1.display();

	}

}
