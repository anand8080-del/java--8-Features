package java_codes;

public class Revision_23_5_26_Whole_Arrays4 {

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
            
           System.out.println("************************************************************************");
		
           
           int [][][] arr1 = new int[3][][];
           int num1=0;
           arr1[0]=new int[3][3];
           arr1[1]= new int[2][2];
           arr1[2]= new int[1][1];
           
           for(int i=0;i<arr1.length;i++)
           {
        	   for(int j=0;j<arr1[i].length;j++)
        	   {
        		   for(int k=0;k<arr1[i].length;k++)
        		   {
        		   arr1[i][j][k]=num1;
        		   num1++;
        		   }
        	   }
           }
           
           for(int i=0;i<arr1.length;i++)
           {
        	   for(int j=0;j<arr1[i].length;j++)
        	   {
        		   for(int k=0;k<arr1[i].length;k++)
        		   {
        		     System.out.print(arr1[i][j][k]+" ");
        		   }
        		   System.out.println();
        	   }
        	  
        	   
           }
           
           System.out.println("********************************************************");
           //Inverse matrix using an  Array Initializer
           
           int [][]arr2 = {{10,11,12},{13,14,15},{16,17,18}};
           for(int i=0;i<arr2.length;i++)
           {
        	   
           }
           
	}

}
