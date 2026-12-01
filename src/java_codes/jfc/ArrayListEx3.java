package java_codes.jfc;

import java.util.*;             
                         //REMOVE DUPLICATE ELEMENTS IN AN ARRAYLIST

public class ArrayListEx3 {

	public static void main(String[] args) {
		
		ArrayList<Integer> sn = new ArrayList<Integer>(Arrays.asList(10,20,30,10,20,60,50,80));
		
		ArrayList<Integer> sn2 = new ArrayList<Integer>();   //<> not type safe  <Integer> its type safe
		
		for(int num : sn)
		{
			if(!sn2.contains(num))
			{
				sn2.add(num);
			}
		}
		
		System.out.println(sn2);
	}

}
