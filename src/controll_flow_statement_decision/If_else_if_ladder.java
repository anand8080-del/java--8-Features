package controll_flow_statement_decision;

public class If_else_if_ladder {

	public static void main(String[] args) {
	 
		int marks=96;
		String grade="ab";
		
		if(marks<80 && grade=="ab")
		{
			
		System.out.println("toper");	
		}
		else if(marks<95 || grade=="bc")
		{
			System.out.println("not be a topper");
			
		}
		
		else if (marks>=95 || grade=="ab")
		{
			
	      System.out.println("first topper");
			
		}
		
		
		else 
		{
			System.out.println("average student");
			
			
		}
	}

}
     // LADDER STATEMENT USE FOR APPLY MULTIPLE CONDITIONS
     //if first condition is true then execute the program when an first condition is false at that time check next condition
    // next condition is also false then check again next condition these process continuous...
    // all conditions are false then else condition is execute 

