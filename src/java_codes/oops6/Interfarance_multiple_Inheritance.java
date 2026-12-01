package java_codes.oops6;

interface Collage 
{
	void collage();  // bydefault public abstract void student();
}
interface Faculty
{
	public abstract void faculty();
	
}

class Student implements Collage , Faculty
{
	public void collage()
	{
		
		System.out.println("collage mainly made up for the students");
	}
	
	public void faculty()
	{
		System.out.println("Faculty is also for the students");
		
	}
	
	public void info()
	{
		System.out.println("Student inherits the both parent classes Collage and the Facultyy");
	}

	
}



public class Interfarance_multiple_Inheritance {

	public static void main(String[] args) {
		
		Collage xx = new Student();
		xx.collage();
		
	    Faculty xy = new Student();
	    xy.faculty();
	    
	    Student xz = new Student();
	    xz.info();
		

	}

}
