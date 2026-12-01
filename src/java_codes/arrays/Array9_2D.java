package java_codes.arrays;

public class Array9_2D {

	public static void main(String[] args) {
		
int [][] arr= new int [3][3];
int num=1;
for(int i=0;i<arr.length;i++)
{
	for(int j=0;j<arr[i].length;j++)
	{
		arr[i][j]=num;
		num++;
		
	}
}


int [][] arr1= new int [3][3];
int num1=9;
for(int i=0;i<arr1.length;i++)
{
	for(int j=0;j<arr1[i].length;j++)
	{
		arr1[i][j]=num1;
		num1--;
	}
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
	}
	

}
