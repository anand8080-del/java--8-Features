package java_codes.jfc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

public class BLinkedList4 {
                               // FIND THE MIDDLE ELEMENT OF AN LINKED LIST
	public static void main(String[] args) {
		
		LinkedList<Integer> xx = new LinkedList<Integer>(Arrays.asList(10,20,30,40,50,60,7,0,22));
		
		int result = (xx.size()/2);
          
		System.out.println(xx.get(result));
		
		
		//find the duplicate element in linkedList
		
//        LinkedList<Integer> sn = new LinkedList<Integer>(Arrays.asList(10,20,30,10,20,60,50,80));
//		
//		LinkedList<Integer> sn2 = new LinkedList<Integer>();   //<> not type safe  <Integer> its type safe
//		
//		for(int num : sn)
//		{
//			if(!sn2.contains(num))
//			{
//				sn2.add(num);
//			}
//		}
//		
//		System.out.println(sn2);
	}

}
