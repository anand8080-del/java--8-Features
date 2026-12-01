package java_codes;

public class Revision_23_5_26_Whole_Arrays3 {

	public static void main(String[] args) {
		
		//print the diagonal Arrayy all diagonals are 1
		System.out.println("**************************Identity Matrix****************************");
		int num=0;
		int [][]arr = new int[4][4];
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(i==j)
				{
					arr[i][j]=1;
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
		
		
		System.out.println("**********************Diagonal Matrix****************************");
		//identity matrix only diagonals 1 remaining all 0s
		
		
		int [][]arr1 = new int[4][4];
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=0;j<arr1[i].length;j++)
			{
				if(i==j)
				{
					arr1[i][j]=1;
					
				}
				else
				{
					arr1[i][j]=0;
				}
			}
		}
		
		for(int i=0;i<arr1.length;i++)
		{
			for(int j=0;j<arr1[i].length;j++)
			{
				System.out.print(arr1[i][j]+" ");
			}
			
			System.out.println();
		}
		
		System.out.println("*******************Transpose Of Matrix**************************");
		System.out.println("Original Matrix");
		int [] [] arr3 = new int [3] [3];
		int num3=1;
		for(int i=0;i<arr3.length;i++)
		{
			for(int j=0;j<arr3[i].length;j++)
			{
				arr3[i][j]=num3;
				num3++;
			}
		}
		for(int i=0;i<arr3.length;i++)
		{
			for(int j=0;j<arr3[i].length;j++)
			{
				System.out.print(arr3[i][j]+" ");
			}
			System.out.println();
		}
		
		System.out.println("Transpose matrix");
		
		for(int i=0;i<arr3.length;i++)
		{
			for(int j=0;j<arr3[i].length;j++)
			{
				System.out.print(arr3[j][i]+" ");
			}
			System.out.println();
		}
		
		System.out.println("********************Traingular Matrix*************************");
		System.out.println("Upper Traingular Matrix");
		int [][]arr4 = new int[4][4];
		int num4=1;
		for(int i=0;i<arr4.length;i++)
		{
			for(int j=0;j<arr4[i].length;j++)
			{
				if(i>j)
				{
					arr4[i][j]=0;
				}
				else 
				{
					arr4[i][j]=num4;
					num4++;
					
				}
			}
			
		}
		
		for(int i=0;i<arr4.length;i++)
		{
			for(int j=0;j<arr4[i].length;j++)
			{
				
				
				System.out.print(arr4[i][j]+" ");
			}
			System.out.println();
			}
		
		System.out.println("Lower Traingular Matrix");
		
		int [][]arr5 = new int[4][4];
		int num5=1;
		for(int i=0;i<arr5.length;i++)
		{
			for(int j=0;j<arr5[i].length;j++)
			{
				if(i<j)
				{
					arr5[i][j]=0;
				}
				else 
				{
					arr5[i][j]=num5;
					num5++;
					
				}
			}
			
		}
		
		for(int i=0;i<arr5.length;i++)
		{
			for(int j=0;j<arr5[i].length;j++)
			{
				
				
				System.out.print(arr5[i][j]+" ");
			}
			System.out.println();
			}
		
	}

}
