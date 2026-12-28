package method;
class student{
	String name;
	int age;
	student(){
		name="anu";
		age=20;
	}
	void display(){
		System.out.println("name : "+name);
		System.out.println("age : "+age);
		
	}
}

public class DefaultConstructor {

	public static void main(String[] args) {
		student s=new student();
		s.display();
		

	}

}
