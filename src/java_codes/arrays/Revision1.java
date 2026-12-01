package java_codes.arrays;

public class Revision1 {

	public static void main(String[] args) {
		
		
		//jagged arrray
		int num=1;
		int sum=0;
		int mult =0;
		int [] [] arr= new int [4][];
		arr[0]=new int [4];
		arr[1]= new int [0];
		arr[2]= new int [8];
		arr[3]= new int [2];
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
			arr[i][j]=num;
			num++;
			sum+=num;
			mult*=num;
			
		}
			
		
		}
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
			System.out.print(arr[i][j]);
			
		}
			System.out.println();
			
		
			
			
		
		}
		System.out.println("*******************************************");
		System.out.println(sum);
	     System.out.println(mult);
	    


		
		
        }
}


