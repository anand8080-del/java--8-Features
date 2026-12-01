package java_codes.oops;

public class Local_variables {

	public static void main(String[] args) {
		
   Department maths = new Department();
   maths.str="Anand";
   maths.salary=121211.022;
   maths.gender='M';
   
   Department science = new Department();
   science.str="tejas";
   science.salary=45445.25;
   science.gender='F';
   
   maths.employee();
   science.employee();
   
   //String str="anand";
   //*******System.out.println(salary);********//
   // its can't be  a work because local variable not be a work in outside the method
 //  System.out.println(science.names);
 //  System.out.println(maths.names );
   
   
   
	}

}

class Department
{
	String str;
	double salary;
	char gender;
	
	public void employee()
	{
		String str = "nandkishor";
		System.out.println(str);
		
		System.out.println(str );
		System.out.println(salary);
		
		int salary1=100000;
		System.out.println(salary1);    //LOCAL VARIABLES BECOUSE ITS INSIDE THE CLASS AND INSIDE THE METHOD 
	
	
		}
		
	}
	

