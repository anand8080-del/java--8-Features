package java_codes;

import java.util.HashSet;
                      // IN COSTOOM CLASSES YOU NEED TO WRITE EQULAS , HASHCODE AND TOSTRING 
class Student61
{
	int id;
	String name;
	String gender;
	
	public Student61(int id , String name , String gender)
	{
		this.id=id;
		this.name=name;
		this.gender=gender;
		
	}
	
	public boolean equals(Object obj)
	{
		Student61 std = (Student61)obj;
		
		return this.id==std.id;
	}
	
	public int hashCode()
	{
		return id;
	}
	
	public String toString()
	{
		return id+" "+name+" "+gender;
	}
}

public class Revision5_9_7_26_ListHashset1 {

	public static void main(String[] args) {
	
       Student61 std1 = new Student61(1,"Anand","male");
       Student61 std2 = new Student61(2,"Anuradha","female");
       Student61 std3 = new Student61(1,"tuka","male");
       
       HashSet<Student61> H1 = new HashSet<>();
       
       H1.add(std1);
       H1.add(std2);
       H1.add(std3);
       
       System.out.println(H1);
    		   
	}

}
