package java_codes.oops;

class School
{
	int roll;
	String name;
	String result;
	static final String Owner_name="Owner of the School is ravii shastri";
	static String School_name;
	int studentid;
	char grade;
	
	
	
	public void info()
	{
		
		System.out.println("name of the student is:  "+name);
		//System.out.println(School_name);
		//System.out.println(Owner_name);
		System.out.println("Result of an student is:  "+result);
		System.out.println("Student is is:  "+studentid);
		System.out.println("the grade obtained by student is:  "+grade);
		System.out.println("roll number of student is:  "+roll);
	}
	
	public static void unchanged_info()
	{
	
		System.out.println("name of the School is    "+School_name);
		System.out.println(Owner_name);
	}
	
	public School(int roll, String name, char grade ,String result,String School_name ,int studentid)
	{
//		roll=x;
//		name=y;
//		grade=z;
		
		this.name=name;
		this.grade=grade;
		this.result=result;
		this.roll=roll;
		this.School_name=School_name;
		this.studentid=studentid;
		
		
		
	}
	
	public School()
	{
	   
	    
	}
	
	
}

public class Revision_constructor {

	public static void main(String[] args) {
		
		School ANN = new School(12,"anand",'a',"pass", "vp collage",2);
		ANN.info();
		School.unchanged_info();
		a X = new a();
		X.Student_name="anand";
		X.Student_no=55;
		X.gatevalue();
		X.gatename();
		System.out.println(X.Student_no);
		System.out.println(X.Student_name);
		System.out.println("*******************************************************");
		System.out.println(X.gatevalue());
		System.out.println(X.gatename());
		laptop s = new laptop();
	    System.out.println(s);
		
		

	// setter getter in java 
		
	}

}


class a
{
	int  Student_no;
	static String Student_name;
	
	
	
	public void setter(int Student_no, String Student_name)
	{
		this.Student_no=Student_no;
		this.Student_name=Student_name;
	}
	
	public int  gatevalue()
	{
		//System.out.println(Student_no);
		return Student_no;
	}
	
	public String gatename()
	{
		//System.out.println(Student_name);
		return Student_name;
	}
}

//  constructor jumping using the this keyword


   class laptop
   {
	   
	   public laptop()
	   {
		   this(1);
		   System.out.println(3);
	   }
	   public laptop(int i)
	   {
		   this('a');
		   System.out.println(2);
	   }
	   public laptop(char j)
	   {
		   System.out.println('1');
	   }
   }










