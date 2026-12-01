package java_codes;

import java.util.Scanner;

public class Revision_16_5_26_Whole_Arrays1 {

	public static void main(String args[]) {
		
		// add 500 elements in Array at a time with the help For Loop
		int arr[] = new int[500];
		for(int i=0;i<=499;i++)
		{
			arr[i] =i*10;
			//System.out.println(arr[i]);
		}
		System.out.println(arr[12]);
		
		System.out.println("---------------------------------------------------");
		//for the Array Initilizer
		
		int [] arr1= {1,2,3,0,4,5,6,7,8,9};
		
		for(int i=0;i<10;i++)
		{
			System.out.println(arr1[8]);
		}
		
		System.out.println("--------------------------------------------------");
		//Program
		
		int counter=0;
		
		int []arr2 = new int[151];
		for(int i=0;i<151;i++)
		{
			if(i==0)
			{
				continue;
			}
			
			if(i%50==0)
			{
				System.out.println(" "+i);
				counter++;
			}
			
			arr2[i]=i;
		}
		
		System.out.println(counter);
		System.out.println(arr2.length);
		
		System.out.println("----------------------------------------------------------");
		
		//CALCULATE THE HIGHEST NUMBER OF AN ARRAY
		
		int num=Integer.MIN_VALUE;
		//int num=0;
		int []arr3= {10,5,6,20,4,1,80,50,60,2,3,30,300,3,2,5,5,255,5};
		for(int i =0;i<arr3.length;i++)
		{
			if(arr3[i]>num)
			{
				num=arr3[i];
			}
			
		}
		
		System.out.println(num);
		System.out.println("--------------------------------------------------------------");
		
		
		
		
		//calculate the Lowest number in Array
		
		int num1=Integer.MAX_VALUE;
		int []arr4 = {41,655,4,6,46,5,5,52,5,24,5,12,8,874,588,8555,855,855,-5,-2,-4564};
		for(int i=0;i<arr4.length;i++)
		{
			if(arr4[i]<num1)
			{
				num1=arr4[i];
			}
		}
		
		System.out.println(num1);
		System.out.println("_______________________________________________________________");
		
		
		//find the second highest number in an Array
		//calculate third highest number in array
		
		int secondHighest =Integer.MIN_VALUE;
		
		int thirdHighest=Integer.MIN_VALUE;
		
		int num5=Integer.MIN_VALUE;
		
		int [] arr5= {12,14,25,20,20,58,62,54,65,57,98,89};
		for(int i=0;i<arr5.length;i++)
		{
			if(arr5[i]>num5)
			{
				secondHighest=num5;
				num5=arr5[i];
			}
			
			if(arr5[i]>secondHighest && arr5[i]<num5)
			{
				thirdHighest=secondHighest;
				secondHighest=arr5[i];
			}
			
			if(arr5[i]>thirdHighest && arr5[i]<secondHighest)
			{
				thirdHighest=arr5[i];
				
			}
		}
		
		System.out.println(num5);
		System.out.println("second highest: " + secondHighest);
		System.out.println("third Highest is: "+thirdHighest);
		
		System.out.println("-----------------------------------------------------------");
		
		//calculate the percentage of Students marks with the help of scanner class
		
//		int arr6[] = new int[3];
//		Scanner sc = new Scanner(System.in);
//		System.out.println("Enter a Physics marks");
//		arr6[0] =sc.nextInt();
//		System.out.println("Enter a Chemistry marks");
//		arr6[1] =sc.nextInt();
//		System.out.println("Enter a Maths marks");
//		arr6[2] =sc.nextInt();
//		
//		
//		System.out.println("this is your Physiccs marks "+  arr6[0]);
//		System.out.println("this is your Chemistry marks "+arr6[1]);
//		System.out.println("this is your Mathematics marks "+ arr6[2]);
//		
//		int sum_array = (arr6[0]+arr6[1]+arr6[2]);
//		int percentage = arr6[0]+arr6[1]+arr6[2]/3*100;
//		System.out.println("here its sum of your marks "+ sum_array);
//	
//		System.out.println(percentage);
//		
//		System.out.println("---------------------------------------------------------");
//		
		
		//reverse the Array 
		
		int []arr7 = {10,20,30,40,60,70,80,90,100};
		for(int i=arr7.length-1;i>=0;i--)
		{
			System.out.println(arr7[i]);
		}
		System.out.println("----------------------------------------------------");
		  //move all 0s to the end 
		//10 two pointers and in-place modification
		
//		int arr8[]= {10,20,0,25,0,0,20,01,0,52,0};
//		int []arr9 = new int[arr8.length];
//		int second=0;
//		
//		for(int i=0;i<arr8.length;i++)
//		{
//			if(arr8[i]!=0)
//			{
//				arr9[second]=arr[i];
//				second++;
//			}
//			
//		}
//		
//		for(int i=0;i<arr9.length;i++)
//		{
//			System.out.print(arr9[i]+" ");
//		}


		//Shifting all 0s to the End
		
		int arrr[] = {0,1,0,3,12};
		int result[] = new int[arrr.length];
		
		int j=0;
		
		for(int i=0;i<arrr.length;i++)
		{
			if(arrr[i]!=0)
			{
				result[j]=arrr[i];
				j++;
			}
		}
		
		for(int i=0;i<result.length;i++)
		{
			System.out.println(result[i]+ " ");
		}
		
		System.out.println("---------------------------------------------------------");
		
			
		
	}
}
