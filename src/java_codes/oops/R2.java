package java_codes.oops;
class flipkart
{
	String no;
	String name;
	String pincode ;
	String item;
	int price ;
	String state;
	String Adhar_no;
	String city;
	
	public flipkart(String no,String name, String pincode , String item, int price, String state)
	{
		this.no=no;
		this.name=name;
		this.pincode=pincode;
		this.item=item;
		this.price=price;
		this.state= state;
		
	}
	
	public flipkart(String city)
	{
		this.city=city;
	}
	public flipkart()
	{
		System.out.println(Adhar_no);
	}
}
public class R2 {

	public static void main(String[] args) {
		
        flipkart A1 = new flipkart("9822924414","Arjun jagtap","413103","headlights",1200,"maharashtra");
        flipkart A2 = new flipkart();
        flipkart A3 = new flipkart("indapur");
        System.out.println(A1);
        System.out.println(A2);
        System.out.println(A3);
	}

}
