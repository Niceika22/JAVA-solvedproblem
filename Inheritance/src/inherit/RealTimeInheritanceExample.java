package inherit;
class person{
	String name;
	int age;
	person(String name,int age){
		this.name=name;
		this.age=age;
	}
	
}
class employee extends person{
	int empid;
	double salary;
	employee(String name,int age,int empid,double salary){
		super(name,age);//super keyword is uses to access the constructor of the parent class to the child class
		this.empid=empid;
		this.salary=salary;
	}
	
}
class manager extends employee{
	String department;
	manager(String name,int age,int empid,double salary,String department){
		super(name,age,empid,salary);
		this.department=department;
	}
	void display() {
		System.out.println("name: "+name);
		System.out.println("age: "+age);
		System.out.println("empid: "+empid);
		System.out.println("salary: "+salary);
		System.out.println("department: "+department);
	}
	
}

public class RealTimeInheritanceExample {

	public static void main(String[] args) {
		manager m=new manager("anu",20,101,50000,"cse");
		m.display();
		

	}

}
