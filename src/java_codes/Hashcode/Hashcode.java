package java_codes.Hashcode;
// hashcode always rerturn integer value to object

class Student
{
  int id;
  String name;
  
  public Student(int id, String name)
  {
	  this.id=id;
	  this.name=name;
	  
  }
}

public class Hashcode {

	public static void main(String[] args) {
		
		// when you have to create differant object it gives a differant hascodes.....
		//asigned data is same but memory adress is differant becouse of it diffn hashcodes are generated... 
       
		Student std = new Student(1,"Anuradha");
		Student std2 =  new Student(1,"Anuradha");
		
		System.out.println(std.hashCode());
		System.out.println(std2.hashCode());
		
		
	}
}
