package java_codes.oops;

public class Instance_variables {

	public static void main(String[] args) {
		Student A = new Student();
		//A.m1();
		
		A.roll_no=14;
		
		A.name="anand";
		
		Student B = new Student();
		
		B.roll_no=15;
		B.name="Anuuu";
		
		//System.out.println(B.roll_no);
		//System.out.println(A.name);
	       A.m1();
	       B.m1();
	}	
       

}
  class Student
  
  
  {
	  int roll_no;
	  String name;
	  
	  public void m1 ()
	  {
		  System.out.println(name);
		  System.out.println(roll_no);
		  
	  }
  }
  
  
  
  
  
  