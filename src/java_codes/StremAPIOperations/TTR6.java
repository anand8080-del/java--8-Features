package java_codes.StremAPIOperations;

import java.util.List;

class Employes
{
	int id;
	String name;
	double salary;
	
	public Employes(int id,String name,double salary)
	{
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	public boolean equals(Object obj)
	{
		return this.id==id;
		
	}
	
	public int hashCode()
	{
		return id;
	}
	
	public String toString()
	{
		return this.id+" "+
		this.name+" "+
		this.salary;
	}
}

public class TTR6 {

	public static void main(String[] args) {
		Employes E1 = new Employes(1,"Anand",2222.022);
		Employes E2 = new Employes(1,"Anuragh",3330.022);
		Employes E3 = new Employes(2,"Ankit",7888.0252);
		Employes E4 = new Employes(2,"Anuj",500000.00);
		
		List<Employes> list = List.of(E1,E2,E3,E4);
		
		list.stream()
		.distinct()
		.forEach((i) -> {System.out.println(i);});


	}
}
