package java_codes.controll_flow_statement_decision;

public class Continue_statement {

	public static void main(String[] args) {
		for (int i=0;i<10;i++)
		{
			if(i==5)
			{
				continue;
				//System.out.println(i);
				//continue;     //its skip the value 5 and gives remaining o/p
				//define: skip the current iteration or execution
				//break;    // it breaks the after 5 numbers 
				//def: terminate the whole loop that means after the break stops the execution these block
				
			}
			System.out.println(i);
		}
	}

}
