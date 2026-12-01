package java_codes.loops;

public class Combined_example {

	public static void main(String[] args) {
		for (int i=1;i<=100;i++)
		{
	    
			switch(i) {
			
			case 1: {
				if(i<=200) {
					System.out.println(i);
				}
				break;
				
				
			}
			case 2: {
				
				if(i>=10) {
					System.out.println("number is grater than 10");
				}
				else {
					System.out.println("false");
				}
				break;
				
			}
			default: {
				System.out.println("invalid number");
			}
				
				
			}
			
			
			
			
			
		}

	}

}
