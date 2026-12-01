package java_codes;

import java.util.ArrayList;
import java.util.Arrays;

public class Revision5_9_7_26_ListArray2 {

	public static void main(String[] args) {
		// calculate the highest number and lowest number in Array
		int num=Integer.MAX_VALUE;
		int num1= Integer.MIN_VALUE;
		
		int second=0;
		
		int second2=0;
		
		ArrayList<Integer> A1 = new ArrayList<>(Arrays.asList(10,20,30,45,88,52,52,5,2,5,2,554,5,5,5,5,55));

		for(int arre : A1)
		{
			if(arre<num)
			{
				second=num;
				num=arre;
			}
		}
		
		System.out.println("the lowest Number is : "+num);
		System.out.println(second);
		
		
		for(int aer : A1)
		{
			if(aer>num1)
			{
				second2=num;
				num1=aer;
			}
		}
		System.out.println(num1);
		
		System.out.println(second2);
	}
	
	
	

}
