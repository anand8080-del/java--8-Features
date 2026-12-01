package java_codes.arrays;

public class Array13_triangular {

	public static void main(String[] args) {
		int [] [] arr = new int [3] [3];
		int counter=10;
		System.out.println("UPPER TRAINGULAR MATRIX");
		for (int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{          
				if (i>j)      
				{
				arr[i][j]=0;
				
				}
				else
				{
					arr[i][j]=counter;
					counter++;
				}
				System.out.print(arr[i][j]+" ");
				
				
			}
			System.out.println();
		}
       System.out.println("LOWER TRAINGULAR MATRIX");
       int [][] arr1= new int [3][3];
       int  num=10;
       for(int i=0;i<arr1.length;i++)
       {
    	   for(int j=0;j<arr1[i].length;j++)
    	   {
    		   if(i<j)
    		   {
    			   arr1[i][j]=0;
    			   
    			   
    		   }
    		   else {
    			   arr1[i][j]=num;
    			   num++;
    		   }
    		   System.out.print(arr1[i][j]+ " ");
    		   
    	   }
    	   System.out.println();
       }
       
	}
}

/**
 *   0   1  2
 *0  00 01 02
 *1  10 11 12
 *2  20 21 22
 * */
