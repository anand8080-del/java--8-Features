package java_codes.jfc;

import java.util.ArrayList;

class Employee33
{
	int Empid;
	String name;
	String Email;
    double salary;
    
    
    Employee33(int Empid,String name , String Email , double salary)
    {
    	this.Empid=Empid;
    	this.name=name;
    	this.Email=Email;
    	this.salary=salary;
    }
    
    public void info()
    {
    	System.out.println("Eployee id iis: "+Empid);
    	System.out.println("the name of an Employee is: "+name);
    	System.out.println("the Email of Employee is: "+Email);
    	System.out.println("the salary of Employee is: "+salary);
    }
}



public class ArrayListEx8 {

	public static void main(String[] args) {
		
		ArrayList<Employee33> sc = new ArrayList<Employee33>();
		Employee33 aa = new Employee33(11,"anand","anandjagtap@8080", 50000);
		aa.info();
	    sc.add(aa);
	    System.out.println();
	    
	    Employee33 aaa =  new Employee33(12,"Tejas","kaletejas66@gmail.com",60000);
	    sc.add(aaa);
	    aaa.info();
	    System.out.println();
	    
	    
	    Employee33 a1 = new Employee33(13,"yash","anandjagtap1010@gmail.com",30000);
	    sc.add(a1);
	    a1.info();
	    
		
		
		
	}

}
