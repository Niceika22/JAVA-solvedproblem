package inherit;
class animal1{
	void eat() {
		System.out.println("eaing");
	}

}
class dog1 extends animal1{
	void bark() {
		System.out.println("dog barks");
	}
	
}
class puppy extends dog1{
	void weep() {
		System.out.println("puppy weeps");
	}
}

public class MultilevelInheritance {

	public static void main(String[] args) {
		puppy p=new puppy();
		p.eat();
		p.bark();
		p.weep();
		

	}

}
