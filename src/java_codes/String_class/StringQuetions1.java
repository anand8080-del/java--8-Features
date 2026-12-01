package java_codes.String_class;

public class StringQuetions1 {

	public static void main(String[] args) {
    //Q1) REVERSE THE GIVEN STRING
		//anand
		//01234
		// String rev="";
		
		/**
		 * String name = "anand";
		 * for(int i=name.length-1;i>=0;i--;)
		 * {
		 *  rev=rev+charAt(i);
		 *  }
		 *  Syso(rev);
		 */
		
		String name="anand";
		String rev="";
		for(int i=name.length()-1;i>=0;i--)
		{
			rev= rev + name.charAt(i);
			///System.out.println(rev);
		}
		System.out.println(rev);

		
		//Q2) find the String is palindrome or not
		
		String pal = "madam";
		String rev1="";
		for(int i= pal.length()-1;i>=0;i--)
		{
			rev1+=pal.charAt(i);
			
			
		}
		System.out.println(rev1);
		
		if(pal.equals(rev1))
		{
			System.out.println("this is palindrom");
		}
		else {
			System.out.println("this is not a palindrom");
		}
				
		
		
		
	}

}
