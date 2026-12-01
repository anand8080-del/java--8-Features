package java_codes;

public class Revision30_12_25 {

	public static void main(String[] args) {
		
		//random size of an and colums that means not fixed 
		
		int [] [] arr = new int[3] [];
		arr[0]= new int[4];
		arr[1]= new int [6];
		arr[2]= new int[8];
		int num=0;
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				arr[i][j]=num;
				num++;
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