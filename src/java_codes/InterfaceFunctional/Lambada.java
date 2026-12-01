package java_codes.InterfaceFunctional;

interface I1 <T>   /// generic //this T is the type but which type is not defined 
{
	void demo(T t1 , T t2);
}

// class A1 implements I1
//{
//	public void demo()
//	{
//		System.out.println("complete method......");
//	}
//}

public class Lambada {

	public static void main(String[] arg) {
		
		I1<Integer> obj = (t1 , t2) -> {
			
			System.out.println(t1+t2);
		};     //this is colled lambda function
		//I1<Integer> obj = (Integer t1 , Integer t2) -> {};
		// -> lambda Symbol
		
		obj.demo(100, 200);
		
		
		
		
		
		
        
	}

}


