package java_codes.oops;



public class Constructor {

	public static void main(String[] args) {
		ANN A = new ANN(12121,"anand",14,'M');
		//Student B= new Student();
		A.information();
		ANN.stat();
		
		

	}

}

class ANN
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
	
	     public ANN()
	{
		System.out.println("it is a non parameterised constructor");
	}
	
	     public ANN(int i, String j, int k, char l) {
	         studentid = i;
	         name = j;
	         roll_no = k;
	         gender = l;
	         
		

	}

}
