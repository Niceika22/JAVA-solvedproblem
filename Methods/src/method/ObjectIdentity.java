package method;

class Student{
	int id;
	String name;
	
}

public class ObjectIdentity {

	public static void main(String[] args) {
		Student s1=new Student();
		Student s2=new Student();
		s1.id=101;
		s1.name="anu";
		s2.id=101;
		s2.name="anu";
		System.out.println(s1==s2);

	}

}
