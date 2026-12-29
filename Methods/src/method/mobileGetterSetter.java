package method;
class mobile{
	private String brand;
	private double price;
	private String model;
	public void setbrand(String brand) {
		this.brand=brand;
	}
	public String getbrand() {
		return brand;
	}
	public void setmodel(String model) {
		this.model=model;
	}
	public String getmodel() {
		return model;
	}
	public void setprice(double price) {
		this.price=price;
	}
	public double getprice() {
		return price;
	}
}

public class mobileGetterSetter {

	public static void main(String[] args) {
		mobile m=new mobile();
		m.setbrand("samsung");
		m.setmodel("s25FE");
		m.setprice(5000);
		System.out.println("brand: "+m.getbrand());
		System.out.println("model: "+m.getmodel());
		System.out.println("price: "+m.getprice());

	}

}
