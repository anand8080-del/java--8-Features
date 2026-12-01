package java_codes.Optional_class;

import java.util.Optional;

import javax.security.auth.login.AccountNotFoundException;



public class Optional_classs1 {
	public static void main(String[] args) throws AccountNotFoundException {
		
		//Optional.of() method 
		
		 Optional<String> AB = Optional.of("welcome dada");
		System.out.println(AB); // you have to print only AB then its give Optional value
		System.out.println(AB.get()); // if you use get() method then its give value 
		
		// Optional.ofNullable()
		
		System.out.println("_____________________________________________________________________");
		
		 Optional<Integer> AB1 = Optional.ofNullable(null);
		System.out.println(AB1);
		//System.out.println(AB1.get()); // if value is null and i have to use get method then NoSuchElement Exception throws
		
		 Optional<Integer> Ab2 = Optional.ofNullable(10);
		System.out.println(Ab2);
		
		System.out.println(Ab2.get());
		
		System.out.println("_____________________________________________________________________");
		
		//isEmpty() method   // Exact opposite process of ispresent
		
		 Optional<String> ab= Optional.ofNullable("Anand");
		System.out.println(ab.isEmpty());
		
		// ifpresent() if value present then print otherwise not return anything becouse the ifPresent reffers the consumers and the return type of consumer is void its csnnot return anything so that 
		System.out.println("________________________________________________________________");
		
		 Optional<String> anuu = Optional.ofNullable(null);
		anuu.ifPresent((i) -> System.out.println(i));
		
		System.out.println("__________________________________________________________________");
		
		//ifPresentOrElse() method in an Details
		
		 Optional<String> anuu1 = Optional.ofNullable(null);
		
		anuu1.ifPresentOrElse(i-> System.out.println(i),() -> System.out.println("better luck next time")
				
				);
	       System.out.println("_________________________________________________________________");
	       
	       //or() method
	       
	      Optional<String> anuu3 = Optional.ofNullable(null);
	       
	      Optional<String> anuu4 = Optional.ofNullable("you have to verify the mobile number");
	       
	      Optional<String> an = anuu3.or(() -> {return anuu4;});
	      
	      System.out.println(an.get());
	      
	      System.out.println("_________________________________________________________________________________");
	      
	      //orElse() method
	      
	      Optional<String> anuu5 = Optional.ofNullable(null);
	      
	     String anuu6= anuu5.orElse("Are you Audable me ");
	     
	     System.out.println(anuu6);
	      
	     System.out.println("___________________________________________________________________________________");
	      
	      //orElseGet() method
	     
	     Optional<String> anuu7 = Optional.ofNullable(null);
	     
	    String res= anuu7.orElseGet(() -> {return "in an orElseGet method if data is empty or null then its return the supplier ";});
	       
		System.out.println(res);
		
		System.out.println("_______________________________________________________________________________________________");
		
		
		 //orElseThrow() method
		
		Optional<String> anuu8 = Optional.ofNullable("write null then NoSuchElement Exception throw");
		
		String res1 = anuu8.orElseThrow();
		
		System.out.println(res1);
		
		System.out.println("___________________________________________________________________-");
		
		// orElseThrow() costom Exception
		
		Optional<String> anuu9 = Optional.ofNullable("anand");
		
		String str = anuu9.orElseThrow(() -> new AccountNotFoundException("heyy your data is  not a present here"));
		System.out.println(str);
		
		System.out.println("___________________________________________________________________________");
		
		//Filter() method
		
		Optional<String> ob1 = Optional.ofNullable("anandaaaaa");
		
		Optional<String> ob2 =  ob1.filter((i) -> {return i.length()>20;});
		
		System.out.println(ob2);
		
		System.out.println("_____________________________________________________________________________-");
		
		// Map() Method 
		
		Optional<String> ab7 = Optional.ofNullable("heyyy pillya");
		
		Optional<Integer> ab8= ab7.map((i) -> {return i.length();});
		System.out.println(ab8);
		System.out.println(ab8.get());
		
		
		System.out.println("___________________________________________________________________________------");
		
		//FlatMap() method
		
		Optional<String> ab9= Optional.ofNullable("ananda");
		
		Optional<String> ab10 = ab9.flatMap((i) -> Optional.of(i.toUpperCase()));
		
		System.out.println(ab10);
		System.out.println(ab10.get());
		
		
	
		
		
		
		
		
		
		
		
		
	     

	}

}

