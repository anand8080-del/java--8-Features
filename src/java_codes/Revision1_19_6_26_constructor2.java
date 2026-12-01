package java_codes;

class Student1
{
	String name;
	int age;
	
	public Student1()
	{
		name="anand";
		age=10;
		
	}
}

public class Revision1_19_6_26_constructor2 {

	public static void main(String[] args) {
		
		Student1 s = new Student1();
		System.out.println(s.name);    //no need to initialize values manually 
		                               // constructor initialize object Automatically if youhave to use constructor in your code 
		System.out.println(s.age);

	}

}
