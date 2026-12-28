package method;
class Car{
	String colour;
	int speed;
	Car(){
		colour="blue";
		speed=10;
	}
	void accelerate(){
		speed=speed+20;
	}
	void brake(){
		speed=0;
	}
	void display() {
		System.out.println("colour : "+colour);
		System.out.println("speed : "+speed);
		System.out.println();
	}
}

public class carClass {

	public static void main(String[] args) {
		Car c1=new Car();
		//car c2=new car();
		c1.display();
		c1.accelerate();
		c1.display();
		c1.brake();
		c1.display();
		

	}

}
