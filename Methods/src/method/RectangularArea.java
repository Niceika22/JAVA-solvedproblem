package method;
class rectangle{
	int length;
	int height;
	rectangle(){
		length=20;
		height=15;
	}
	void area() {
		int area=length*height;
		System.out.println("Area : "+area);
	}
	void perimeter() {
		int perimeter=2*(length+height);
		System.out.println("perimeter : "+perimeter);
	}
}

public class RectangularArea {

	public static void main(String[] args) {
		rectangle r=new rectangle();
		r.area();
		r.perimeter();

	}

}
