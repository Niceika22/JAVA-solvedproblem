package method;
class stude{
	String name;
	int rollno;
	int mark;
	stude(){
		name="unknown";
		rollno=000;
		mark=0;
	}
	stude(String n,int i){
		name=n;
		rollno=i;
		mark=0;
	}
	stude(String n,int i,int m){
		name=n;
		rollno=i;
		mark=m;
	}
	void display() {
		System.out.println("name : "+name);
		System.out.println("rollno : "+rollno);
		System.out.println("mark : "+mark);
		System.out.println();
	}
}

public class ConstructorWithDifferentParameters {

	public static void main(String[] args) {
		stude s1=new stude();
		stude s2=new stude("arun",101);
		stude s3=new stude("priya",102,89);
		s1.display();
		s2.display();
		s3.display();

	}

}
