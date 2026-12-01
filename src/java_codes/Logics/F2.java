package java_codes.Logics;





public class F2 {

	public static void main(String[] args) {
		
		Student A = new Student(12121,"anand",14,'M');
		//Student B= new Student();
		A.information();
		Student.stat();
		
		

	}

}

class Student
{
	int studentid;
	String name;
	int roll_no;
	char gender;
	static final char classes='5';
	
	public void information()  //instance method
	{
		System.out.println(name );
		System.out.println(studentid);
		System.out.println(roll_no);
		System.out.println(gender);
		
		
		
		//System.out.println(classes);
		
		
		
	}
	
	public static void stat()
	{
	  System.out.println(classes);	
	  System.out.println("fifth class of shri shivaji vidyalay bawada");
	}
	
	     public Student()
	{
		System.out.println("it is a non parameterised constructor");
	}
	
	     public Student(int i, String j, int k, char l) {
	         studentid = i;
	         name = j;
	         roll_no = k;
	         gender = l;
		
	}
}
	
	