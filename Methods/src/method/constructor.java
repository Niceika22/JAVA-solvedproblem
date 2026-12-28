package method;
class students{ // class,object and the constructor must be in the same name
	int id;
	String name;
	students(){
		id=101;
		name="nice";
		System.out.println("constructor called");
	}
	void display() {
		System.out.println(id);
		System.out.println(name);
	}
}

public class constructor {

	public static void main(String[] args) {
		students s1=new students();
		s1.display();

	}

}
