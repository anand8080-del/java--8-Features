package java_codes;  //.Equals Behaviour //
                     // Theory available in NoteBook //

class Student21
{
	int id ;
	String name;
	
	public Student21(int id , String name)
	{
		this.id=id;
		this.name=name;
	}
	
	public boolean equals(Object obj)
	{
	     Student21 s = (Student21)obj;
	     
	     return this.id==s.id && this.name.equals(s.name);
	}
}

public class Revision4_5_7_26_EqualsBehaviour {

	public static void main(String[] args) {
		
		Student21 s1 = new Student21(101,"Anand");
		Student21 s2 = new Student21(101,"Anand");
		
		System.out.println(s1.equals(s2));

	}

}
