package inherit;
class animal3{
	void eat() {
		System.out.println("eating");
	}
}
class dog3 extends animal3{
	void bark() {
		System.out.println("dog bark");
	}
	
}
class cat1 extends animal3{
	void meow() {
		System.out.println("cat can meow");
	}
}
class puppy3 extends dog3{
	void weep() {
		System.out.println("puppy weeps");
	}
}

public class HybridInheritance {

	public static void main(String[] args) {
		cat1 c=new cat1();
		c.eat();
		c.meow();
		puppy3 p=new puppy3();
		p.eat();
		p.bark();
		p.weep();
		

	}

}
