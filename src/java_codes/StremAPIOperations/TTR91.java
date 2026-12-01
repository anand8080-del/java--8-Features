package java_codes.StremAPIOperations;
import java.util.List;
import java.util.stream.Stream;

class Employer
{
	int id;
	String name;
	double salary;
	
	public Employer(int id , String name,double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	public String toString()
	{
		return this.id+" "+this.name+" "+this.salary;
	}
}

public class TTR91 {
	
	public static void main(String[] args) {
		List<Integer> list1 = List.of(10,20,30,40,50,6);
		
		Integer res=list1.stream()
		.reduce(0,(i,j) -> {return i+j;});
		System.out.println(res);
		
		Employer E1 = new Employer(10,"Anand",20000.25);
		Employer E2 = new Employer(10,"Ankit",30000.25);
		Employer E3 = new Employer(10,"Anuragh",40000.25);
		Employer E4 = new Employer(10,"Ankush",50000.25);
		
		List<Employer> list = List.of(E1,E2,E3,E4);
		        Double res4= list.stream()
				.map((i) ->{return i.salary;})
		         .reduce(0.0, (i,j) -> {return i+j;});
		        
		        System.out.println("THE TOTAL DISTRUBUTED SALARY OF THIS MONTH IS : "+res4);
		        
		        
		        System.out.println("*****************************************************");
		        
		        List<Integer> xx = List.of(10,20,30,40,50,60,70,80);
				
				int sum11 = xx.stream()
				.reduce(Integer::max).get();
				
				System.out.println(sum11);
		
	}
}
