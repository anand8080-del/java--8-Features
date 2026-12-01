package java_codes.arrays;

public class Array12_transpose {

	public static void main(String[] args) {
		int [][]arr = new int [3][3];
		int num=1;
		System.out.println("ORIGINAL MATRIX:");
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				arr[i][j]=num;
				num++;
				System.out.print(arr[i][j]+" ");
			}
			
			System.out.println();
		}
		System.out.println("TRNSPOSE MATRIX:");
		
		for(int i=0;i<arr.length;i++)
		{
			for (int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[j][i]+" ");
			}
			System.out.println();
			
		}
	}
}