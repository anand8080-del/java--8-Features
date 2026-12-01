package streamapi;

import java.util.List;

class Emp
{
	int id;
	String name;
	double salary;
	
	
	public Emp(int id, String name, double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	public String toString()
	{
		return id+ " "+ name+" "+salary;
	}
}

public class A3StreaAPIOperations6 {

	public static void main(String[] args) {
	 

		Emp ee = new Emp(1,"anand",120000);
		Emp ee1 = new Emp(1,"anand",150000);
		Emp ee2 = new Emp(1,"anand",110000);
		Emp ee3 = new Emp(1,"anand",90000);
		
		
		List<Emp> list= List.of(ee,ee1,ee2,ee3);
		
		list.stream()
        .sorted((i,j) -> {return Double.compare(j.salary, i.salary);})
        .limit(2)
        .skip(1)
        .forEach((i) -> {System.out.println(i);});
        
	}

}
