package java_codes;

class Teachers {
	
	String name;
	int age;
	String address;
	String pincode;
	char gender;
	
	
	public Teachers(String name , int age)	
	{
		this.name=name;
		this.age=age;
	}
	
	public Teachers(String address , String pincode)
	{
		this.address=address;
		this.pincode=pincode;
	}
	
	public Teachers(char gender)
	{
		this.gender=gender;
	}
	
	public void setAddress(String address)
	{	
		this.address=address;	
	}
	
	public String getAddress()
	{
		return address;
	}
	
	
}

public class Revision1_19_6_26_thisKeyword {

	public static void main(String[] args) {
		
		Teachers TT = new Teachers("Anand",21);
		Teachers Ad = new Teachers("pune","414141");

		System.out.println(Ad.getAddress());
	}

}
