package java_codes.jfc;

interface Iadd<T>  // always Abstract or Publlic
{                                 //<T> its a generic tipe safe
	void add(T t1 , T t2);
}

 class Integrater implements Iadd<Integer>
{
	public void add(Integer t1 , Integer t2)
	{
		System.out.println(t1 + t2);
		
	}	
}
 
 class Anand implements Iadd<String>
 {
	 public void add(String t1 , String t2)
	 {
		 System.out.println(t1.toLowerCase()+t2.toLowerCase());
	 }
 }
	
	

public class Generics {

	public static void main(String[] args) {
		
		Iadd<Integer> obj = new Integrater();
		
		obj.add(20, 100);
		
		Iadd<String> obj1 = new Anand();
		obj1.add("ANAND ", "JAGTAP");

	}

}
