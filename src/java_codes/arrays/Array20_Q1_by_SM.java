package java_codes.arrays;

public class Array20_Q1_by_SM {

	public static void main(String[] args) {
		//Q1) PRINT NUMBER OF 7'S ARE IN 2D ARRAY
		int [][]arr = {{4,7,8},{8,8,7}};
		int count=0;

		for(int i=0;i<arr.length;i++)
		    {
			for(int j=0;j<arr[i].length;j++)
			{
				if(arr[i][j]==7)
				{
					count++;
				}
				
			  }
		    }
		for(int i=0;i<arr.length;i++)
	    {
		for(int j=0;j<arr[i].length;j++)
		{
			
		}
		
		}
		System.out.print(count);
		
		
		
		
		
		
		
		//Q2)print out the sum of numbers in second row of the "num" Arrays
		int sum=0;
		int [][] Arr= {{1,4,9},{11,4,3},{11,1,3}};
		
			for(int j=0;j<Arr[1].length;j++)
			{
				sum=sum+Arr[1][j]; 
			                          
			}
			System.out.println(" "+sum);
	}

	}


