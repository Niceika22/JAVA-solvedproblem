package inherit;
class animal{//parent class or super class
	// the class may contains the variables and the methods
	void eat() {
		System.out.println("Animal is eating");
	}
	
}
class dog extends animal{
	//additional variables and methods
	void bark() {
		System.out.println("dog is barking");
	}
	
}

public class singleInheritance {

	public static void main(String[] args) {
		//create object for the child class
		dog d=new dog();
		d.bark();
		d.eat();
		

	}

}
