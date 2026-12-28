package method;
class employee{
	int id;
	String name;
	employee(int n,String s){
		id=n;
		name=s;
	}
	void display() {
		System.out.println("id : "+id);
		System.out.println("name : "+name);
		System.out.println();
	}
}

public class employeeParamaterizedConstrucor {

	public static void main(String[] args) {
		employee e1=new employee(101,"arjun");
		employee e2=new employee(102,"arun");
		e1.display();
		e2.display();
	}

}
