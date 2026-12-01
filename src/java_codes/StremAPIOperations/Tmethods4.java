package java_codes.StremAPIOperations;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;


class Collage
{
	int id;
	String name;
	String dep_name;
	
	
	public Collage(int id,String name , String dep_name)
	{
		this.id=id;
		this.name=name;
		this.dep_name=dep_name;
		
	}
	
	public boolean equals(Object obj)   // String name = String Anand 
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
		this.dep_name;
	}
}

public class Tmethods4 {
	public static void main(String[] args) {
//	List<String> list1 = Arrays.asList("anand","anand","maharashtra","maharashtra");
//	list1.stream()
//	.distinct()
//	.forEach((s) -> {System.out.println(s);});
		
		
		Collage anan= new Collage(1,"Arati","mathematics");
		Collage anan1 = new Collage(1,"Arati","mathematics");
		Collage anan2 = new Collage(3,"Anuradha","Electronics");
		
		
		List<Collage> xx = List.of(anan,anan1,anan2);
		
		xx.stream()
		.distinct()
		.forEach((i) -> {System.out.println(i);});
		
		
		
		

     }
}
