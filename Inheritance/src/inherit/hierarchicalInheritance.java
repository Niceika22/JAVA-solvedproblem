package inherit;
class animal2{
	void eat() {
		System.out.println("eating");
	}
}
class dog2 extends animal2{
	void bark() {
		System.out.println("dog barks");
	}
}
class cat extends animal2{
	void meow() {
		System.out.println("cat can meow");
	}
}

public class hierarchicalInheritance {

	public static void main(String[] args) {
		dog2 d1=new dog2();
		d1.eat();
		d1.bark();
		cat c1=new cat();
		c1.eat();
		c1.meow();
		

	}

}
