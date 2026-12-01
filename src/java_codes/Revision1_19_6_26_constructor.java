package java_codes;

//Example without using Constructor in your Program

class Student 
{
	String name;
	int age;
	
}

public class Revision1_19_6_26_constructor {

	public static void main(String[] args) {
		Student s = new Student();
		System.out.println(s.name);    //in these case we did not use constructor then you need to initialize values manually 
		System.out.println(s.age);     // otherwise null values of veriables are initialize
		
		s.name="anand";
		s.age=10;
		System.out.println(s.name);
		System.out.println(s.age);
	}

}
