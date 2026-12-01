package java_codes.StremAPIOperations;

import java.util.List;
                   //FIND THE SECOND HIGHEST SALARY
class Employ11
{
	int id;
	String name;
	double salary;
	
	public Employ11(int id,String name , double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
		
	}
	
	public String toString()
	{
	    return this.id+"  "+ this.name + " "+this.salary;	
	}
}

public class Tmethods5 {

	public static void main(String[] args) {
		
		//List<Employ11> xx =
				List.of(new Employ11(1,"anand",2222.222),
				new Employ11(2,"samadhan",23321.3221),
				new Employ11(3,"tejas",21221.222),
				new Employ11(4,"ashwin",211555.5))
				.stream()
				.sorted((i,j)-> {return Double.compare(j.salary, i.salary);})
				.limit(2)
				.skip(1)
				.forEach((i) -> {System.out.println("the second higest salary Employee is: "+i);});
				
				
		
		
		
		

	}

}
