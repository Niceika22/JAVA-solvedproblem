package method;
class car1{
	String brand;
	String model;
	static int wheel=4;
	car1(String n,String i){
		brand=n;
		model=i;
	}
	public void display() {
		System.out.println("brand: "+brand);
		System.out.println("model: "+model);
		System.out.println("wheel: "+wheel);
	}
}

public class carStatic {

	public static void main(String[] args) {
		car1 c=new car1("tata","s25");
		c.display();

	}

}
