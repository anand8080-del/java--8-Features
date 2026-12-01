package java_codes.oops;


/*
 * Teacher & Subject

Class Subject: subjectName, code.

Class Teacher: name, Teacher teaches Subject.

Method: showTeacherDetails().

Create one Teacher object linked with a Subject object.
 */


class Stud

{
	String sub_name;
	int code;
	public void showdetails()
	{
		System.out.println(sub_name);
		System.out.println(code);
		
	}
}
		class Teach
		{
		String teacher_name;
		String sub_name;
		public void showdetails()
		{
			
			System.out.println(teacher_name);
			System.out.println(sub_name);
		}
	
	}
		
		
	


public class Example {

	public static void main(String[] args) {
		
		Stud a = new Stud();
		a.sub_name="anand";
		a.code=121;
		 Teach b = new Teach();
		b.teacher_name="anuuu";
		 b.sub_name="maths";
		 
		 a.showdetails();
		 b.showdetails();
		 
		 
		 
		
		
		
		
		
		

	}

}
