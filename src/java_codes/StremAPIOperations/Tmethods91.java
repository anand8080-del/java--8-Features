package java_codes.StremAPIOperations;

import java.util.List;

// reduce with costom class 

class Emplo
{
	double salary;
	int id;
	
	public Emplo(double salary , int id )
	{
		this.salary=salary;
		this.id=id;
		
	}
	
	public String toString()
	{
		return this.salary+" "+this.id;
	}
     
}
public class Tmethods91 {

	public static void main(String[] args) {
		
		List<Emplo> list = List.of(new Emplo(122.12,1),
				new Emplo(5225.52,2),
				new Emplo(5241.552,3));
		
		double sum = list.stream()
		.map((i) -> {return i.salary;})
		.reduce( 0.0, (i,j) -> {return i+j;});
		
		System.out.println(sum);
		

	}

}
