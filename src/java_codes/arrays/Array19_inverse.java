package java_codes.arrays;

public class Array19_inverse {

	public static void main(String[] args) {
		
		int[][]arr= {{10,12,13},{23,21,20},{14,16,17}};
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		System.out.println("INVERSE MATRIX************");
		
		for(int i=arr.length-1;i>=0;i--)
		{
			for(int j=arr[i].length-1;j>=0;j--)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}