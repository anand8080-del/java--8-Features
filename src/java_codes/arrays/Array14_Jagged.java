package java_codes.arrays;

public class Array14_Jagged {

	public static void main(String[] args) {
		 int [][] arr= new int[4][];
		 //initialize j
		 arr[0]=new int [4];
		 arr[1]=new int[1];
		 arr[2]=new int[3];
		 arr[3]=new int[2];
		  int num=1;
		  int sum=0;
		  int total=0;
		  
		  for(int i=0;i<arr.length;i++)
		  {
			  for(int j=0;j<arr[i].length;j++)
			  {
				  arr[i][j]=num;
				  sum=sum*num;   //0+1=>1+2=>3+3=>6+4=>10+5=>15+6=>21+7=>28+8=>36+9=>45+10=>55
				  num++;
				  sum=sum+num;
				 total=i*j;
				
				
				  
			  }
		  }
		  for(int i=0;i<arr.length;i++)
		  {
			  for(int j=0;j<arr[i].length;j++)
			  {
				  System.out.print(arr[i][j]+ " ");
				  
				 
				  
			  }
			  System.out.println();
		  }
		  System.out.println("THE SUM IS :");
             System.out.println(sum);
             System.out.println("multipication of matrix :");
             System.out.println(total);
            
           
	}

}
