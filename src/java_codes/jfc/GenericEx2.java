package java_codes.jfc;

interface Sting<T>
{
	void Add1(T t1 , T t2);
}

 class A<T> implements Sting<T>
{
	public void Add1(T t1 ,T t2) {
		
		System.out.println(t1);
		System.out.println(t2);	
	}


 
 public int getinstanceof(T t)
 {
	 if(t instanceof String)
	 {
		 return  ((String) t).length();
	 }
	 return 0;
 }

}




public class GenericEx2 {

	public static void main(String[] args) {
		
		
		A<String> iad = new A();
		iad.Add1("anand", "samadhan");
		
		System.out.println(iad.getinstanceof("heyyy"));
		

	}

}


