package java_codes.oops;



public class Constructor1 {

	public static void main(String[] args) {
		Department2 Mecanical= new Department2("Chemistry",12,413103,'F',"Anjali");
		Mecanical.DEP_info();   //instance method declare or call with object.instance method name
		System.out.println("**********************************");
		
		
		
		Department2 Computer = new Department2();
		Computer.DEP_info();
		System.out.println("*****************************");
	
		
		
		Department2 Electrical = new Department2();
		Electrical.DEP_info();
		System.out.println("****************************");
		
		
		Department2 Electronics = new Department2("JAVA",112,'f',111111);
		System.out.println("**************************");
		
		
		
		Department2.not_change();  //static method executr .class also
		Electronics.DEP_info();   //instance method declare or call with object.instance method name
		
		

	}
	

}

class Department2
{
	String subject; // instance variables
	int teacherid;
	static final String name="Anuradha";
	char gender;
	int pincode;
    String name2;
	
	public static void  not_change()   //Static method
	{
		System.out.println("the name of the teacher: "+name);
	}
	
	
	
	public void DEP_info()     //instance method
	{
		System.out.println("SHE SPECIALIST IN: "+subject);
		System.out.println("ID PROOF: "+teacherid);
		System.out.println("GENDER: "+gender);
		System.out.println("HER PINCODE IS: "+pincode);
		System.out.println("name of second teacher: "+name2);
		
	}
	
	
	
	
	public Department2(String i,int j,char k,int l)
	{
		subject=i;       // parameter passed to the instance variable
		teacherid=j;
		gender=k;
		pincode=l;
		
	}

	
	
	
	public Department2()
	{
//		System.out.println("this is not a teacher in my department: ");
//		System.out.println("no teacher id available in records: "+teacherid);
//		System.out.println("No record found: "+gender);
//		System.out.println("no information: "+pincode);
//		
		
		//We have provide information when data is not available:👆
		// as your choice provide this values otherwise this gates null values

		
	}
	
	
	
	public Department2(String x,int y,int c,char f,String K)
	{
		subject=x;
		teacherid=y;
		pincode = c;
		gender=f;
		name2=K;
	}
}


