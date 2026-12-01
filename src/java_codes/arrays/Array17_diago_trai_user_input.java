package java_codes.arrays;

import java.util.Scanner;

public class Array17_diago_trai_user_input {

	public static void main(String[] args) {
		Scanner sc= new Scanner (System.in);
		System.out.println("ENTER LENGTH OF ROWS:");
		int m=sc.nextInt();
		System.out.println("ENTER LENGHT OF COLUMNS:");
		int n=sc.nextInt();
		int [][] arr = new int [m][n];
		
		System.out.println("ELEMENT STARTS FROM ENTER VALUE:");
		int num=sc.nextInt();
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=0;j<arr[i].length;j++)
			{
				if(i>j)
				{
					arr[i][j]=0;
				}
		     else if (i==j)
			{
				arr[i][j]=1;				}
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
