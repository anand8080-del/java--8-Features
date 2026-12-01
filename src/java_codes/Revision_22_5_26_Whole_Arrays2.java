package java_codes;

public class Revision_22_5_26_Whole_Arrays2 {

	public static void main(String[] args) {
		
		//print the matrix
//		int arr [] [] = new int [3][3];
//		arr[0][0]=0;
//		arr[0][1]=1;
//		arr[0][2]=2;
//		arr[1][0]=3;
//		arr[1][1]=4;
//		arr[1][2]=5;
//		arr[2][0]=6;
//		arr[2][1]=7;
//		arr[2][2]=8;
//		
//		for(int i=0;i<arr.length;i++)
//		{
//			for(int j=0;j<arr[i].length;j++)
//			{
//				System.out.print(arr[i][j]+" ");
//			}
//			System.out.println();
//		}
//		
		
		
		//print the 2D matrix with the help of Lopps 
		System.out.println("*********************************************************");
		
		int num=0;
		int [][]arr = new int [3] [3];
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
			  arr[i][j]=num;
			  num++;
			}
			System.out.println();
		}
     
		
		
		int num1=9;
		int [][]arr1 = new int[3] [3];
		
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=0;j<arr1[i].length;j++)
			{
				arr1[i][j]=num1;
				num1--;
			}
			System.out.println();
		}
	

		System.out.println("ORIGINAL MATRIX*********");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+" ");
				
			}
			System.out.println();
		}


		System.out.println("REVERSE OF MATRIX:*****");
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=0;j<arr1[i].length;j++)
			{
				System.out.print(arr1[i][j]+" ");
			}
			System.out.println();
		}
		
		
		
		System.out.println("***************************************************");
		
	}

}
