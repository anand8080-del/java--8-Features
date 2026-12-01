package java_codes.Optional_class;

import java.util.List;
import java.util.Optional;



public class Optional_class_Returns_in_StreamApi {

	public static void main(String[] args) {
		
		//max() method in streamApi which return Optional
		
				List<Integer> list1 = List.of(10,20,30,40,50,6,0);
				
				Optional<Integer> res = list1.stream()
				.max((i,j) -> {return i.compare(i, j);});
				
				System.out.println(res);
				
				System.out.println(res.get());
				
				System.out.println("___________________________________________________________");
				
				//Min() method in streamApi which return Optional
				
				List<Integer> an = List.of(10,20,30,40,50,60);
				
				Optional<Integer> name = an.stream()
				.min((i,j) -> {return i.compareTo(j);});
				
				System.out.println(name);
				System.out.println(name.get());
				
				System.out.println("____________________________________________________________-");
				
				// Reduce() method which return Optional
				
				
				Optional<Integer> anand = an.stream()
				.reduce((i,j) -> {return i+j;});
				
				System.out.println(anand );
				
				System.out.println(anand.get());
				
				System.out.println("______________________________________________________________-");
				
				//costom class class of return the Max slarary using Optional Class
			
				
				List<Em> anandd = List.of(
						
						new Em(10,"anand",22125.55),
						new Em(11,"Samadhan",25655.544),
						new Em(12,"tejas",22220.212)
						
						
						);
				
				Optional<Em> anan= anandd.stream()
						.max((i,j) -> {return Double.compare(i.salary, j.salary);});
				
				System.out.println(anan);
				
				System.out.println("_________________________________________________---");
				
				// findAny() this method returns the the optional and get the element index wise as you want 
				//but calls the get nethod is most important in that case 
				
			   List list2 = List.of(10,20,30,40,50,60,70,80,90);
			   
			   Optional<Integer> res2= list2.stream().findAny();
			   System.out.println(list2);
			   System.out.println(list2.get(4));
			   
			   System.out.println("__________________________________________________________");
			   
			   //findAll() method in Stream Api which is returns the Optional 
			   
			   List list3 = List.of(10,210,320,20,50,50,20,5,0);
			   
			   Optional<Integer> res4 = list3.stream().findFirst();
			   
			   System.out.println(res4);
			   System.out.println(res4.get());
			   
			   
			   
				
		
	}

}

class Em
{
	int id;
	String name;
	double salary;
	
	public Em(int id, String name , double salary)
		{
			this.id=id;
			this.name=name;
			this.salary=salary;
			
		}
	
	public String toString()
	{
		return this.id+" "+this.name+ " " +this.salary;
	}
	
	
}
	
