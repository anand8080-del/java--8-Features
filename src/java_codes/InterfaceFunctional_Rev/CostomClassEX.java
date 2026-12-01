package java_codes.InterfaceFunctional_Rev;

import java.util.List;

class STUDENT
{
	int id;
	String name;
	double salary;
	
	public STUDENT(int id , String name,double salary) {
		
		this.id=id;
		this.name=name;
		this.salary=salary;
		
	}
	
	public double Info()
	{
		return salary;
	}
	
	public String toString()
	{
		return this.id+" "+this.name+" salary in decending Orde   "+this.salary;
	}
}

public class CostomClassEX {

	public static void main(String[] args) {
		
		STUDENT std = new STUDENT(101,"Anand",40000);
        STUDENT std1 = new STUDENT(102,"Arati",50000);
        STUDENT std2 = new STUDENT(103,"Anuradha",60000);
        
		
		List<STUDENT> STR = List.of(std,std1,std2);
		STR.stream()
		.sorted((i,j) -> {return Double.compare(j.salary,i.salary);})
		.forEach((i) -> {System.out.println(i);});
         
         
         
	}

}
