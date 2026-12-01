package java_codes.controll_flow_statement_decision;

public class Break_statement {

	public static void main(String[] args) {
		int this_week=3;
		 switch (this_week) {
		 
	    case 1:
	 			 System.out.println("ganapati");
		 break;
	 
     	 case 2:
	 
		System.out.println("mahalaxmi");
		break;
	 
	 case 3: 
		 System.out.println("diwali");
		 break;
		 
	 
	 default :
		 
			 System.out.println("values does not match");
		 }          
		 int num=100;
		 switch(num)
		 {
		 case 50 : 
			 if(num<100) {
			 System.out.println("the number is grater then 100");
				 
			 }
			 else {
				 System.out.println("number is smaller" );
			 }
			 break;
		 
		 
		 case 100: 
			 for (int n=1;n<=100;n++) {
			 
			if (n%2==0) {
			   System.out.println(n);
				break;
			
			}
			else {
				System.out.println("remaining numbers");
			
			}
			 }
		 
		 
       	 case 10: 
		 System.out.println("happy");
             break;
		         
		       default: 
			 System.out.println("invalid input");
		 
		 }
}
}


