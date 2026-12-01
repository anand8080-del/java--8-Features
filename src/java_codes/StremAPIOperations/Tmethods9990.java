package java_codes.StremAPIOperations;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

class Employe78
{
	int id;
	String dept;
	double salary;
	
	public Employe78(int id,String dept,double salary)
	{
		this.id=id;
		this.dept=dept;
		this.salary=salary;
		
	}
	
	public String  toString()
	{
		return this.id+" "+this.dept+" "+this.salary	;
	}
}

public class Tmethods9990 {

	public static void main(String[] args) {
//		 groupingBy() method of an colle ctors class
//		Map<Integer,List<String>> mpa = List.of("anand","tejas","tejas","anand" ,"anand1")
//				.stream()
//				.collect(Collectors.groupingBy(String::length));
//		
//		System.out.println(mpa);
		
		List<Employe78> list1 = List.of(
				
				new Employe78(1,"IT",78000),
				new Employe78(2,"IT",2220.255),
				new Employe78(3,"HR",2222222.25454));
		
		Map<Integer,List<Employe78>> mp =list1.stream()
		.collect(Collectors.groupingBy((s) -> (s.id)));
		
			//System.out.println(list1);
			
			for(Entry<Integer, List<Employe78>> m:mp.entrySet())
			{
				m.getValue()
				.stream()
				.sorted((i,j) -> {return Double.compare(i.id, j.id);})
				.limit(2)
				//.skip(1)
				.forEach(System.out::println);
			}
{
	
}
				
				
				
				
				

	}

}
