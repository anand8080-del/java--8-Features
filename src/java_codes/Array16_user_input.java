package java_codes;
import java.util.Scanner;
public class Array16_user_input {

	public static void main(String[] args) {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("ENTER THE LENGTH OF ARRAY:");
		 int m= sc.nextInt();
		 
		 int [][] arr = new int [m][];
		 
		 for(int cl=0;cl<arr.length;cl++)  //always write here arr.length. you have to write length that is same as the array length
			                              //you have to put grater than array value then its can,t added new rows
		 { 
			 System.out.println("LENGTH OF COLUM"+ (cl+1) +":");
			 int column= sc.nextInt();     //arr[0]=new int[4];
			                               //arr[1]=new int[3];  //thats why you can't add more columns than array lengths these is not possible to assign value
			                               //arr[2]=new int[2];
			                               
			 arr[cl]=new int[column];
			 
		 }
		 
		 System.out.println("ENTER STARTS ELEMENT:");
		 int num=sc.nextInt();
		 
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
