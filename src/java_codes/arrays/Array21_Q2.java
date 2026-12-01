package java_codes.arrays;

public class Array21_Q2 {

	public static void main(String[] args) {
		//Q2)print out the sum of numbers in second row of the "num" Arrays
				int sum=0;
				
				
				int [][] Arr= {{1,4,9},{11,4,3},{11,1,3}};
				
				for(int j=0;j<Arr[2].length;j++)
				{
					sum+=Arr[2][j];  //Addition of third row
				   // sum+=Arr[1][j];  //Addition of second row
				   // sum+=Arr[0][j];  //Addition of first row
					
				}
				System.out.println(" the sum of third row is: "+sum);
				
				
				
				
		//Q2)print sum of the 2D ARRAY		
				int counter=0;
				
				for(int i=0;i<Arr.length;i++)
				{
					for(int j=0;j<Arr[i].length;j++)
					{
						counter+=Arr[i][j];
					}
				}
				System.out.println("total addition is :"+counter);
				
				
				
		//PRINT OUT THE SUM OF NUMBERS IN FIRST COLUM OF 2D ARRAY		
				int sum1=0;
				for(int i=0;i<Arr.length;i++)
					
				{
					sum1+=Arr[i][0];   //ADDITION OF FIRST COLUMN
					//sum1+=Arr[i][1]; //ADDITION OF second COLUMN
					//sum1+=Arr[i][2]; //ADDITION OF third COLUMN
					
				}
				System.out.println("ADDITION OF FIRST COLUM: "+sum1);
				
				
				//printout the sum of colum;
				
				int [][] arrr= {{1,4,11},{2,4,12},{3,4,13}};
				int sum2=0;
				for(int i=0;i<arrr.length;i++)
				{
					for (int j=0;j<arrr[i].length;j++)
					{
						if(i==j)
						{
							sum2+=arrr[i][j];
								
						}
						
						
					
				}
					}
					
				for(int i=0;i<arrr.length;i++)
					
				{
					for (int j=0;j<arrr[i].length;j++)
					{
						if(i==j)
						{
						System.out.println(sum2);
					        
						}
					}
					
				}
				
	}
	

}

