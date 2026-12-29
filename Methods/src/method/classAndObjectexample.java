package method;
class car{
	String colour="black";//properties - variable
	int speed=0;
	void accelerate() {   //behaviour - methods
		speed=speed+20;
	}
	void brak() {
		speed=0;
	}
	void display() {
		System.out.println("Colour: "+colour);
		System.out.println("speed: "+speed);
	}
}

public class classAndObjectexample {

	public static void main(String[] args) {
		car c2=new car();

		c2.display();
		c2.accelerate();
		c2.display();
		c2.brak();
		c2.display();

	}

}
