package java_codes.oops;

public class May {

	public static void main(String[] args) {
		
		department s1= new department();
		
		
			
		   
		    
			
		s1.names="swatii";
		s1.names="anuradha";
		s1.names="pratiksha";
		s1.names="shradha";
		
		s1.proffession="ME";
		s1.proffession="PHD";
		s1.proffession="BTECH";
		s1.proffession="BE";
		
		
		
		System.out.println("TEACHERS IN COLLAGE: "+s1.teachers);
		System.out.println("NAME OF THAT TEACHER: "+s1.names);
		System.out.println("SHE'S QUALIFICATION: "+s1.proffession);
		
		//////////////////////////////////////////////////////////////////
		
		
		student s2=new student();
		s2.count=1;
		s2.distinction="first class";
		s2.grade='a';
		
		
		System.out.println("count of the students: "+s2.count);
		System.out.println("student distinction: "+s2.distinction);
		System.out.println("grade of that student is: "+s2.grade);
		
	////////////////////////////////////////////////////////////////////	

		
		
		
		
	}
	
}                      
class department
{
	int teachers=1;
	String names ;
	String proffession;
	
}

class student
{
int count;
String distinction;
char grade;
}
class fund
{
float anuual_day;
float enginnering_day;
float sandup;
}


        




	

