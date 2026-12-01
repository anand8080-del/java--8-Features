package java_codes.StremAPIOperations;
                                   //SECOND HIGHEST SALARY WITH COSTOM CLASS
import java.util.List;



class Companyy
{
	int id;
	String name;
	double emp_salary;
	
	public Companyy(int id,String name,double emp_salary)
	{
		this.id=id;
		this.name=name;
		this.emp_salary=emp_salary;
	}
	
	public String toString()
	{
		return this.id+" "+this.name+ " "+this.emp_salary;
	}
}

public class TTR7 {

	public static void main(String[] args) {
		
		Companyy n1 = new Companyy(1,"Anand",2000000.25552);
		Companyy n2 = new Companyy(2,"Anuradha",110000.3255);
		Companyy n3 = new Companyy(3,"Ajjjj",520000.2555);
		
		List<Companyy> list1 = List.of(n1,n2,n3);
		
		list1.stream()
		.sorted((i,j) -> {return (int) Double.compare(j.emp_salary, i.emp_salary);})
		.limit(2)   
		.skip(1)
		.forEach((i) -> {System.out.println("THE SECOND HIGHEST SALARY IS : "+i);});

		
		
//		List<Integer> list1 = List.of(10,20,30,50,5,60,2,-3,10,80);
//		list1.stream()
//		.sorted((i,j) ->{return Integer.compare(j, i);})
//		.limit(2)
//		.skip(1)
//		.forEach((i) -> {System.out.println("THE SECOND HIGHEST NUMBER IS : "+i);});
				

	}

}
