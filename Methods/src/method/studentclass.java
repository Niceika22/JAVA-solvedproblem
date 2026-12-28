package method;
class s{
	String name;
	int rollno;
	int marks;
	s(String i,int n,int m){
		name=i;
		rollno=n;
		marks=m;
	}
	void display() {
		System.out.println("name : "+name);
		System.out.println("rollno : "+rollno);
		System.out.println("marks : "+marks);
		System.out.println();
	}
}

public class studentclass {

	public static void main(String[] args) {
		s s1=new s("nice",101,99);
		s s2=new s("anu",102,38);
		s1.display();
		s2.display();

	}

}
