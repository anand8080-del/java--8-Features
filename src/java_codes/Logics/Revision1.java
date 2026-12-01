package java_codes.Logics;

public class Revision1 {

	public static void main(String[] args) {
		//square pattern
		
		/*
		 *   *
		 *   **
		 *   ***
		 *   ****
		 */
		
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=i;j++)                          
			{
				System.out.print("*");
			}
			System.out.println();
		}	//2)
		
			/*
			 *     **** 
			 *     ***
			 *     **
			 *     *
			 */
			
			for(int i1=5;i1>1;i1--)
			{
				for(int j1=1;j1<i1;j1++)
				{
					System.out.print("*");
				}
				System.out.println();
				
			}
			
			
//			if (i==1)
//			{
//				System.out.println("****");
//			}
//		    else if(i==2) {
//				
//				System.out.println("***");
//			}
//			else if(i==3)
//			{
//				System.out.println("**");
//			}
//			else
//			{
//				System.out.println("*");
//			}
//		}

			
			//print the sum of even numbers in 1000
			int sum=0;
			int sum1=0;
			for(int k=1;k<1000;k++)
			{
				if(k%2==0)
				{
					//System.out.println(k);
					sum+=k;
				}
				
				else
				{
					sum1+=k;
					
				}
			}
			System.out.println(sum);
			System.out.println(sum1);
			
			
			for(int c=1;c<100;c++)
			{
				for(int n = 1;n<=10;n++)
				{
					System.out.println(c*n);
					
				}
			}
			
			System.out.println();
			
			
			
			
			
			
			int s=0;
			int t=1;
			while (t<=10)
			{
				for(int z=1;z<=10;z++)
				{
					System.out.println(t*z);
				}
				t++;
				
			}
			System.out.println();
			
			
	}

}

