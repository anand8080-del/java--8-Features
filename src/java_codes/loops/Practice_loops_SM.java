package java_codes.loops;

public class Practice_loops_SM {

	public static void main(String[] args) {
		
		
		for (int i = 2;i<=200;i++) {
			boolean isprime = true;
			for(int k=2;k<i;k++) {
				
				if(i%k==0) {
					isprime = false;
					
				}
				
				
			}
			
			if (isprime==true) {
				
				System.out.println(i);
			}
		}
		
		int anan=0;
		while (anan<10)
		{
			
			System.out.println("anand");
			anan++;
		}
		
		
		// print 1 to 10 numbers using while loop
		int i=1;
		while(i<=10)
		{
			System.out.println(i);
			i++;
		}
		
		
		// addition of 1 to 10 numbers using while loop
		int sum=1;  // when sum=0  1,3,6,10,15,21,28,36,45,55..
		int j=1;
		while (j<=10)
		{
		  sum=sum+j;// 2,4,7,11,16,22,29,37,46,56 it works in these format.
		  j++;
		
		}
		
	      System.out.println(sum);	
		
	      
	      //REVERSE OF THE GIVEN NUMBER
	   /**   int n=10899;
	     int  rev=0;
	     while (n>0)
	     {
	    	 int lastdigit=n%10;
	    	 rev=(rev*10)+lastdigit;
	    	 n=n/10;
	     }
	     System.out.println(rev);
	      
	      */
	      
	      //20899 =>99802
	      int n =20899;
	      int rev=0;
	      while(n>0)
	      {
	    	int lastdigit=n%10;
	    	  rev=(rev*10)+lastdigit;    //9 
	    	  n=n/10;                            //(9*10)+9 => 99     (99*10)+8 => 998
	    	                              //(998*10)+0 => 9980   (9980*10)+2 =>99802
	    	  //n=n/10  its remove last digit from num and add into reverse first
	      }
	      System.out.println(rev);
	      
	}

}
