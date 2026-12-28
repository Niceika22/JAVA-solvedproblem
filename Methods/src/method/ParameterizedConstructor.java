package method;
class stu{
	int id;
	String name;
	stu(int i,String n){
		id=i;
		name=n;
	}
	void display() {
		System.out.println("id : "+id);
		System.out.println("name : "+name);
	}
}

public class ParameterizedConstructor {

	public static void main(String[] args) {
		stu s1=new stu(101,"arun");
		stu s2=new stu(102,"anu");
		stu s3=new stu(103,"ammu");
		s1.display();
		s2.display();
		s3.display();
		
		
		
		
		
		

	}

}
