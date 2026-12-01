package java_codes.jfc;

//Create class As generics

interface MA<T>
{
	void big(T t1 , T t2);
}

class Anans<T> implements MA<T>
{
	public void big(T t1 , T t2)
	{
		//System.out.println(t1+t2);  // java does not know who is T becouse of its it cant perform any Operation
		System.out.println(t1);
		System.out.println(t2);
		
	}
	
	public int  GateIn(T t)
	{
		if(t instanceof String)
		{
			return ((String) t).length();
		}
		return 0;
		
	}

	
}

public class genericsEx3 {

	public static void main(String[] args) {
		
      Anans<String> obj = new Anans<String>();
      
      obj.big("anand", "samadhan");
      
      System.out.println(obj.GateIn("heyyyy"));
	}

}
