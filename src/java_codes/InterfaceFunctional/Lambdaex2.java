package java_codes.InterfaceFunctional;

interface II1<T, R>
{
	R A1(T t1 , T t2 );
	
}


public class Lambdaex2 {

	

	public static void main(String[] args) {
		
		II1 <Integer , String > Obj1 = (t1 , t2 )  -> {
			
			
			
			return 	"the number is " + t1  + t2 ;
			
			
			
		};
		
		String name = Obj1.A1(100, 200);
		System.out.println(name );
		

	}
	
	

}
