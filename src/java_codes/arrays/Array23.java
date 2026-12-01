package java_codes.arrays;
import java.util.*;
public class Array23 {

	public static void main(String[] args) {
		
		int [] arr= {5,4,3,2,1};
		Arrays.sort(arr);
		System.out.println("ASSENDING ORDER OF AN INTEGER: ");
		for(int num : arr)
		{
			System.out.print(" "+	num);
			
		}
		System.out.println("      DESENDING ORDER OF INTEGER");
		Integer []arr2= {11,10,15,4,5};
	 Arrays.sort(arr2, Collections.reverseOrder());
	   for(int num : arr2)
	   {
		   System.out.print(" "+num+" ");
	   }
	}
}
