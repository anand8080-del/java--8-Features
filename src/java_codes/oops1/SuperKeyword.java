package java_codes.oops1;

class Studenttt
{
	
	int roll;
	String name ;
	public Studenttt(String name , int roll)
	{
		this.name=name;
		this.roll=roll;
	}
	public void info()
	{
		System.out.println("this student is the first class student with the marks of an 90");
	}
}

class Student2 extends Studenttt
{

   public Student2(String name, int roll) {
		super(name, roll);
		
	}

   public void info2()
   {
	   System.out.println(super.name);
	   System.out.println(super.roll);
	   super.info();
   }
	
}

public class SuperKeyword {

	public static void main(String[] args) {
		
		Student2 xx = new Student2("anand",55);
		Student2 xy = new Student2("anand2",5565);
		
		xx.info2();
		
		
		

	}

}
