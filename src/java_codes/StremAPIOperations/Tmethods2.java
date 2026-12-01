package java_codes.StremAPIOperations;
import java.util.List;
import java.util.ArrayList;



class Employeeee
{
	int id;
	String name;
	double salary;
	
	public Employeeee(int id , String name,double salary)
	{
		this.id=id;
		this.name=name;
		this.salary= salary;
		
	}
	
	public String info()
	{
		return id + " "+name +" "+salary;
		
	}
}

public class Tmethods2 {

	public static void main(String[] args) {
		
		
		
		Employeeee  xx1 = new Employeeee(3,"anand",200000.0);
		Employeeee  xx2 = new Employeeee(2,"anuradha ",1000000.00);
		Employeeee  xx3 = new Employeeee(4,"raj",20000);
		Employeeee  xx4 = new Employeeee(1,"rani",52522);
		
		
		List<Employeeee> list2 = List.of(xx1,xx2,xx3,xx4);
		
		list2.stream()
		.sorted((i,j) -> {return Integer.compare((int)j.salary, (int) i.salary);})
		.forEach((i) -> {System.out.println(i.salary);});
		
		
		
		

	}

}
