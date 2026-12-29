package method;
class product{
	private int productid;
	private String productname;
	private double quantity;
	public void setdetails(int productid,String productname,double quantity) {
		this.productid=productid;
		this.productname=productname;
		this.quantity=quantity;
	}
	void display() {
		System.out.println("productid: "+productid);
		System.out.println("productname: "+productname);
		System.out.println("quantity: "+quantity);
	}
	
}

public class productSetterGetter {

	public static void main(String[] args) {
		product p=new product();
		p.setdetails(101,"bike",2.0);
		p.display();
		// TODO Auto-generated method stub

	}

}
