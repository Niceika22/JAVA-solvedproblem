package method;
class Employe{
	int empid;
	String name;
	int salary;
	Employe(int n,String i,int s){
		empid=n;
		name=i;
		salary=s;
	}
	void display() {
		System.out.println("empid : "+empid);
		System.out.println("name : "+name);
		System.out.println("salary : "+salary);
	}
}

public class employeeParameterizedConstructor {

	public static void main(String[] args) {
		Employe e=new Employe(101,"john",5000);
		e.display();

	}

}
