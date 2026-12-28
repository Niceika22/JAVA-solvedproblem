package method;
class box{
	int length;
	int breadth;
	int height;
	box(){
		length=1;
		breadth=1;
		height=1;
	}
	box(int a){
		length=a;
		breadth=a;
		height=a;
	}
	box(int l,int b,int h){
		length = l;
        breadth = b;
        height = h;
	}
	void calculateVolume() {
        int volume = length * breadth * height;
        System.out.println("Volume: " + volume);
    }
}

public class overloadingConstructor {

	public static void main(String[] args) {
		box b1=new box();
		box b2=new box(5);
		box b3=new box(10,5,2);
		
		b1.calculateVolume();
        b2.calculateVolume();
        b3.calculateVolume();

	}

}
