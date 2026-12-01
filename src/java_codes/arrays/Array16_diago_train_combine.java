package java_codes.arrays;

public class Array16_diago_train_combine {

	public static void main(String[] args) {
		int [][] arr= new int [3][3];
		int num=10;
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(i==j)
				{
					arr[i][j]=1;
					
				}
				else if(i<=j)
				{
					arr[i][j]=0;
					
				}
				else
				{
					arr[i][j]=num;
					num++;
					
				}
				
				
			}
			
		}
		
           for(int i=0;i<arr.length;i++)
           {
        	   for(int j=0;j<arr[i].length;j++)
        	   {
        		   System.out.print(arr[i][j]+" ");
        	   }
        	   System.out.println();
           }
	}

}
