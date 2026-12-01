package streamapi;

import java.util.List;

// instance method refferance //
class Employ44
{
	public boolean filter(double salary)
	{
		return salary>20000;
	}
	
	
	public void info(String salary)
	{
		System.out.println("for the diwali festival give the 5000 bonus which Employee having salary grater than "+ salary);
	}
	
	
	
	public String mapping(int i)
	{
		if(i<=20000)
		{
			System.out.println("yiu are Eligible for the 2000 bounus");
			
			return "";
		}
		
		return "you are not Eligible for the any bonus";
		
		
	}
}
	

public class A3StreamApiOperation9 {

	public static void main(String[] args) {
		
        Employ44 employee = new Employ44();
        
        List<Integer> list = List.of(10000,20000,30000,50000,80000,90000,7000,22000,33000);
        
       list.stream()
       .filter(employee::filter)
       .map(employee::mapping)
       .forEach(employee::info);
       
       
        
		
		
	}

}
