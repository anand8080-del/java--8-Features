package java_codes.jfc;

import java.util.LinkedList;
import java.util.List;

public class Revision5_9_7_26_ListLinked5 {

	public static void main(String[] args) {
		
		// find the middle element in an list
		
		LinkedList<Integer> list1 = new LinkedList<>(List.of(10,20,3,0,20,3,40,50,60,70));

           int result =list1.size()/2;
           
           System.out.println(list1.get(result));
           
           
           System.out.println("=========================================================");
           
           
           //find the duplicate elements in linkedlist
           
           LinkedList<Integer> list2 = new LinkedList<>();
           
           for(int res:list1)
           {
        	     if(!list2.contains(res))
        	     {
        	    	   list2.add(res);
        	     }
           }
           
           System.out.println(list2);
	}

}
