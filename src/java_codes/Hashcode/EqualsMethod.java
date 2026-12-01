package java_codes.Hashcode;

class TATA
{
	int id;
	String name;
	double price;
	
	public TATA(int id, String name, double price)
	{
	   this.id=id;
	   this.name=name;
	   this.price=price;
	   
	}
	
	public boolean equals(Object obj)
	{
		TATA t = (TATA)obj;
		
		return this.id==t.id && this.name.equals(t.name) && this.price==t.price;
	}
}

public class EqualsMethod {

	public static void main(String[] args) {
		
        TATA t1 = new TATA(1,"anand",655.5);
        TATA t2 = new TATA(1,"anand",655.5);
        System.out.println(t1.equals(t2));
	}
}
