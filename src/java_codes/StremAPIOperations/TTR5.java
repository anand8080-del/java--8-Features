package java_codes.StremAPIOperations;

import java.util.List;

class Employees
{
	int id;
	String name;
	String email;
	double salary;
	
	public Employees(int id,String name,String email,double salary)
	{
		this.id=id;
		this.name=name;
		this.email=email;
		this.salary=salary;
	}
	public String toString()
	{
		return this.id+" "+this.name+" "+this.email+" "+this.salary;
	}
	
}

public class TTR5 {

	public static void main(String[] args) {
		
		Employees E1 = new Employees(10,"Anand","A@80",50000);
		Employees E2 = new Employees(7,"Ankit","An@80",20000);
		Employees E3 = new Employees(2,"Anuj","Aj@80",20000);
		Employees E4 = new Employees(1,"Anuragh","Anuragh@80",60000);
		Employees E5 = new Employees(15,"Anuuuu","Anuuu@80",650000);
		
		List<Employees> list = List.of(E1,E2,E3,E4,E5);
		list.stream()
		.sorted((i,j) -> {return Integer.compare(i.id, j.id);})
		.forEach((i) -> {System.out.println(i);});

	}

}
