package java_codes.oops5;



 public class MainmethodOverload {
	 
	 public static void main()
	 {
		 System.out.println("heyyy i am overload main method");
	 }

	public static void main(String[] args) {
		
		MainmethodOverload xx = new MainmethodOverload();
		xx.main();
		
		Animall xy = new Animall();
		xy.main("heyyyyyyy");
		xy.main();
		

	}
	
	 

}
 
 class Animall
 {
	 public void main()
	 {
		 System.out.println("heyyy i try to changing return type");
	 }
	 
	 public String main(String name)
	 {
		 System.out.println("its possible to overloading with the changing return type but parameter differant assigned is most important");
		 return "heyyy its possible";
		 
	 }
 }
