package java_codes.jfc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
                         // calculate highest number and lowest number 
                         // MAX number or MIN number

public class ArraylistEX4 {

	public static void main(String[] args) {
		
		ArrayList<Integer> num = new ArrayList<>(Arrays.asList(10,20,30,4,50,40,8,-2,-100,100,55,20,44,66,5000,0,2,2,2,4,56,50000,8,1,2));
		
		int num2=Integer.MIN_VALUE;  //0 is also  
		for(int i : num)
		{
			
			if(i>num2)
			{
				
				num2=i;
			}
		}
                
		System.out.println("the highest number is: "+num2);
		
		
		int num3=Integer.MAX_VALUE;
		
		for(int i1 : num)
		{
			if(i1<num3)
			{
				num3=i1;
			}
		}
		System.out.println("the lowest number is: "+num3);
		
		
		System.out.println("max number is:"+Collections.max(num));
		System.out.println("the min number is"+Collections.min(num));
	}

}
