package method;

class stud{
	int id;
	String name;
	int marks;
	stud(){
		id=0;
		name="unknown";
		marks=0;
	}
	stud(int i,String n){
		id=i;
		name=n;
		marks=0;
	}
	stud(int i,String n,int m){
		id=i;
		name=n;
		marks=m;
	}
	void display() {
		System.out.println("id : "+id);
		System.out.println("name : "+name);
		System.out.println("marks : "+marks);
		System.out.println();
	}
}

public class constructorOverLoading {

	public static void main(String[] args) {
		stud s1=new stud();
		stud s2=new stud(102,"anu");
		stud s3=new stud(101,"abi",50);
		s1.display();
		s2.display();
		s3.display();

	}

}
