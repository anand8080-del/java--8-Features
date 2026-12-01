package java_codes;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;



//Array List //

public class Revision5_9_7_26_ListArray1 {

	public static void main(String[] args) {
		//Example1) remove the duplicate Elements in ArrayList
		
		ArrayList<Integer> A1 = new ArrayList<>(Arrays.asList(10,20,30,10,20,40,50,60,50,60,80,70,80,70));
		
		ArrayList<Integer> A2 = new ArrayList<>();
		
		Iterator<Integer> itr =A1.iterator();
		
		for(int ass:A1)
		{
			if(!A2.contains(ass))
			{
				A2.add(ass);
			}
		}
		
		System.out.println(A2);
		System.out.println("the size of the ArrayList is : "+A2.size());
	}

}
